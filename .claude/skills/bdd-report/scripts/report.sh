#!/usr/bin/env sh
cd "$(dirname "$0")/../../../.." || exit 1
rm -f target/cucumber-report.html target/cucumber-report.json
./mvnw test "-Dcucumber.plugin=pretty,html:target/cucumber-report.html,json:target/cucumber-report.json"
if [ ! -f target/cucumber-report.json ]; then
  echo "Aucun résultat Cucumber, voir la sortie Maven ci-dessus" >&2
  exit 1
fi
echo "Rapport HTML : target/cucumber-report.html"
echo "Résultats JSON : target/cucumber-report.json"
