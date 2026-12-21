package com.trekr.backend;

import com.jayway.jsonpath.JsonPath;
import io.zonky.test.db.postgres.embedded.EmbeddedPostgres;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.FileSystemResource;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.test.web.servlet.MockMvc;

import javax.sql.DataSource;
import java.io.IOException;

import static org.springframework.http.HttpHeaders.AUTHORIZATION;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "spring.jpa.hibernate.ddl-auto=none",
        "spring.sql.init.mode=never",
        "jwt.secret=finance-test-only-secret-not-for-production"
})
@AutoConfigureMockMvc
class FinanceApiTests {

    @Autowired
    private MockMvc mvc;

    @Test
    void signedInUserCanRecordAndReadBackIncome() throws Exception {
        var registration = mvc.perform(post("/api/auth/register")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {"username":"income-tester","email":"income@example.test","password":"test-password"}
                                """))
                .andExpect(status().isCreated())
                .andReturn();
        String token = JsonPath.read(registration.getResponse().getContentAsString(), "$.token");
        String authorization = "Bearer " + token;

        mvc.perform(post("/api/finance/start").header(AUTHORIZATION, authorization)
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {"spendingBudget":50,"savingBudget":20,"investingBudget":20,"donationBudget":5,"credit":5}
                                """))
                .andExpect(status().isCreated());

        mvc.perform(post("/api/finance/incomes").header(AUTHORIZATION, authorization)
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {"date":"2024-01-15","amount":123.45}
                                """))
                .andExpect(status().isCreated());

        mvc.perform(get("/api/finance/incomes").header(AUTHORIZATION, authorization))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.incomes.length()").value(1))
                .andExpect(jsonPath("$.incomes[0].date").value("2024-01-15"))
                .andExpect(jsonPath("$.incomes[0].amount").value(123.45));
    }

    @TestConfiguration(proxyBeanMethods = false)
    static class DisposableDatabase {
        @Bean(destroyMethod = "close")
        EmbeddedPostgres postgres() throws IOException {
            return EmbeddedPostgres.start();
        }

        @Bean
        DataSource dataSource(EmbeddedPostgres postgres) {
            var dataSource = postgres.getPostgresDatabase();
            // The repo DDL drops its schema. Run it only on this fresh instance.
            new ResourceDatabasePopulator(new FileSystemResource("../db-scripts/ddl.sql")).execute(dataSource);
            return dataSource;
        }
    }
}
