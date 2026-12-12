echo Run functional tests against the local stack (http://localhost:9080)
echo Report: func-test/build/spock-reports/index.html

cd func-test
gradlew clean build
