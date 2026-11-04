---
name: bdd-report
description: Generates the Cucumber HTML report and summarises failures in business language.
disable-model-invocation: true
---

# bdd-report

Produces the HTML report of the test run, then reads it for the team. The agent diagnoses, the human decides and fixes.

## Steps

1. **Generate the report.** From the repository root, run `.claude/skills/bdd-report/scripts/report.sh`, or `.claude/skills/bdd-report/scripts/report.ps1` on Windows. The script succeeds even with failing tests and prints the paths of the HTML report and the JSON results. Done when both paths are printed. An error exit means the build is broken, to show to the user.
2. **Read the JSON results.** Done when every scenario is classified as passed, failed or undefined, with the failing step and its `error_message` for each failure.
3. **Trace the cause.** For each failure, read the step definition of the failing step, then the domain code it calls. Done when each failure points to the line that produces the actual value, classified as a code, scenario or environment cause.
4. **Summarise for the user.**
   - Totals of passed and failed scenarios.
   - For each failure, the broken business rule in one sentence the trio can read, the example row involved, expected and actual values, the likely cause with file and line.
   - The path of the HTML report to open in a browser.
