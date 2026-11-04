Set-Location (Join-Path $PSScriptRoot "..\..\..\..")
Remove-Item target\cucumber-report.html, target\cucumber-report.json -ErrorAction SilentlyContinue
.\mvnw.cmd test '-Dcucumber.plugin=pretty,html:target/cucumber-report.html,json:target/cucumber-report.json'
if (-not (Test-Path target\cucumber-report.json)) {
    Write-Error "No Cucumber results, see the Maven output above"
    exit 1
}
Write-Output "HTML report: target/cucumber-report.html"
Write-Output "JSON results: target/cucumber-report.json"
exit 0
