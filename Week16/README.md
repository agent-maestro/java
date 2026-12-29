# Fleet API integration tests

Open pom.xml with JDK 21. In this folder run `mvn clean test`. GitHub Actions runs the same test suite on pushes and pull requests affecting this project. The workflow lives at the repository root in .github/workflows/fleet-ci.yml.

FleetHttpTest starts Spring Boot and Tomcat on a random port. TestRestTemplate exercises the four seeded vehicles through the real controllers, services, JPA and a separate fleet_http in-memory H2 database. Tests check a truck, a missing ID, malformed JSON, fleet totals and two export outcomes. A local JDK HttpServer receives actual SDK PUT requests with dummy credentials. A 200 response verifies the returned key matches the path. A 500 response verifies the API returns only an error and a request ID, and the summary still works afterward. No AWS setup is needed.

After the tests pass, a fresh runner builds the JAR, starts it and checks its health. To reproduce on Linux with curl and Python 3, run `mvn clean package` followed by `bash ci/smoke.sh`. Port 18080 must be free.
