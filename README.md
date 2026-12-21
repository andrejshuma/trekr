# trekr

## Starting the app

**Prerequisites:** Docker, Java 21, Node 22.

1. **Database** (any OS):
   ```sh
   docker compose up -d db
   ```
2. **Backend** (from the repo root):
   - Linux / Mac: `cd backend && ./mvnw spring-boot:run`
   - Windows: `cd backend; .\mvnw.cmd spring-boot:run`

   Needs `SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/trekr`, `SPRING_DATASOURCE_USERNAME=trekr`, `SPRING_DATASOURCE_PASSWORD=trekr`, and a `JWT_SECRET` of 32+ chars. Put them in a `.env` file in the repo root or `backend/`; the backend loads it before starting.
3. **Frontend:**
   ```sh
   cd frontend && npm install && npm run dev
   ```
   Opens at http://localhost:5173.

Alternatively, `docker compose up -d` runs db + backend + frontend images together.

Trekr преставува веб апликација за следење на прогрес во сите свери на самоподобрување. Во базата на податоци ќе се чуваат информации за корисниците кои ги внесуваат константно при користење на апликацијата и кои се релеватни за нивниот прогрес во одредена бранша, како нивната промена во килажа, секојдневни типови и должини на тренинзи, нивните финанциски придобивки, инвестиции и месечен буџет и дневна листа на дисциплински задачи. Веб апликацијата ќе биде платформа за следење на секојдневен прогрес и ќе им дозволи на корисниците да ги следат и ажурираат своите цели...
