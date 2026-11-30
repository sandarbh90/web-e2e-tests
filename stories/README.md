# stories

`jira_agent` writes one file per Jira story here (`<KEY>.md`) with the acceptance criteria.
`playwright-test` reads these to generate feature files. Commit them alongside the tests so reviewers
can see which AC each scenario covers.
