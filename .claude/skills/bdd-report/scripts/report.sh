#!/usr/bin/env sh
cd "$(dirname "$0")/../../../.." || exit 1
rm -f target/cucumber-report.html target/cucumber-report.json
./mvnw test "-Dcucumber.plugin=pretty,html:target/cucumber-report.html,json:target/cucumber-report.json"
if [ ! -f target/cucumber-report.json ]; then
  echo "No Cucumber results, see the Maven output above" >&2
  exit 1
fi
echo "HTML report: target/cucumber-report.html"
echo "JSON results: target/cucumber-report.json"
