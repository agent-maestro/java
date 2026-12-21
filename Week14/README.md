# Fleet API · Week 14

Open pom.xml in IntelliJ with JDK 21. Run Maven `clean verify` to build and test. See [START-HERE.md](START-HERE.md) for the local run, EC2 deployment, and AWS lab. [WEEK13.md](WEEK13.md) preserves the original course notes.

Both src/main/java and src/test/java use the base package `net.skillspire.fleet`. The Spring Boot entry point and context test stay at that level.

| Package | Application code | Tests |
|---|---|---|
| aspect | HTTP request logging via a servlet filter | RequestLogTest |
| controller | Fleet, vehicle and export endpoints | VehicleControllerTest, CloudTest |
| model | Vehicle types, battery, entity and summaries | ElectricCarTest |
| repository | JPA persistence and fleet totals | VehicleRepositoryTest |
| service | Vehicle lookups, totals and S3 export | VehicleServiceTest |
| util | Seed data and S3 client configuration | FleetSeederTest |

CloudTest exercises the export endpoint with a mock S3 client. No AWS credentials are needed for the tests.
