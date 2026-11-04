Set-Location (Join-Path $PSScriptRoot "..\..\..\..")
Remove-Item target\cucumber-report.html, target\cucumber-report.json -ErrorAction SilentlyContinue
.\mvnw.cmd test '-Dcucumber.plugin=pretty,html:target/cucumber-report.html,json:target/cucumber-report.json'
if (-not (Test-Path target\cucumber-report.json)) {
    Write-Error "Aucun résultat Cucumber, voir la sortie Maven ci-dessus"
    exit 1
}
Write-Output "Rapport HTML : target/cucumber-report.html"
Write-Output "Résultats JSON : target/cucumber-report.json"
exit 0
