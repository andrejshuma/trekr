# Code review template

## Brief to send

- **Repository / working directory:** {REPO_PATH}
- **Summary:** {DESCRIPTION}
- **Implemented:** {WHAT_WAS_IMPLEMENTED}
- **Plan or requirements:** {PLAN_OR_REQUIREMENTS}
- **Base:** {BASE_SHA}
- **Target:** {HEAD_SHA} (state whether this includes working-tree changes)
- **Exact diff:** {DIFF_OR_READABLE_ARTIFACT_PATH}
- **Validation already run and known gaps:** {VALIDATION}

Review only; do not edit files. Check the diff and relevant surrounding code against the requirements. Look for regressions, missing behavior, and meaningful test gaps. Report only actionable findings you can support with evidence. Say what you could not inspect or verify, and do not claim tests ran unless you have evidence.

## Severity rubric

| Severity | Use when |
| --- | --- |
| **Critical** | The change risks severe harm such as data loss, a serious security exposure, or a major outage. Stop immediately. |
| **Important** | A real regression, unmet requirement, or meaningful test gap makes the change unsafe to proceed with, but the impact is not Critical. Fix before proceeding. |
| **Mild** | A concrete, limited-impact issue worth fixing, but not a blocker. Record a follow-up if deferred. |
| **Minor** | Optional clarity or maintenance polish with no material behavior or safety impact. Skip if not worth the churn. |

## Review report

**Scope and validation:** What was reviewed, checks and results, and any gaps.

Repeat the following block once per finding, sorted from Critical to Minor. Explain the issue first, then assign exactly one severity. Do not duplicate findings. If there are none, write **No issues found.**

### [Actionable finding title]
- **Explanation:** At `path/to/file:line`, describe what happens, under which condition, and why it matters. Cite the source, test, or requirement that supports the claim.
- **Severity:** [Critical / Important / Mild / Minor — choose one]
- **Suggested fix:** Smallest change that addresses the issue.

**Assessment:** Ready, ready with follow-ups, blocked, or incomplete (no readiness verdict). Name any gaps or unresolved findings.
