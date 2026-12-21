# Pull requests

1. **Open.** Stage and commit only task-related changes. Push your task branch and open a GitHub PR against the repository's default branch. Summarize the change, link or name its ticket if there is one, list checks and results, and call out any rollout risks.
2. **Review.** Request review from another human. An agent review or the author's own sign-off does not count. Resolve requested changes and get fresh approval after changes to the reviewed diff.
3. **Merge.** Merge only through the GitHub PR, after at least one other human has approved the current changes and all required checks pass. Never push to the default branch, merge into it locally, or bypass required review.

## GitHub enforcement (repository admin)

Protect the default branch with a ruleset or branch protection: require a pull request, require at least one approving review, dismiss stale approvals on new commits, and disallow bypasses (including administrators). Until an admin enables these settings, this is an agent policy, not a GitHub-enforced gate.
