# JCC Week 13 Friday completed project: verified and packaged Fleet API (instructor and TA answer)

Answer key. Share only `JCC_Week13_Friday_demo` with students.

Built on `Wednesday/code/JCC_Week13_Wednesday_demo_complete` (with Wednesday's optional POST).
Spring Boot 3.5.7, Java 21, Maven. `pom.xml` and `application.properties` are unchanged from
Wednesday. This is the Fleet deployment example for Week 14: `target/fleet-api-0.0.1-SNAPSHOT.jar`.

Differences from the starter (`diff -r`):

- `VehicleController.java`: `getVehicle` returns `ResponseEntity<VehicleSummary>`, 404 when the
  service returns null (TODO 1); `GET /vehicles` list method `getVehicles` (TODO 2b) with the
  optional `@RequestParam brand` (TODO 5c, if ahead); imports `java.util.List` and `RequestParam`.
- `VehicleService.java`: `findAll()` (TODO 2a), `summary()` (TODO 3a), `findByBrand` (TODO 5b, if ahead).
- `FleetController.java` (TODO 3b): `GET /fleet/summary`. The starter file holds only comments.
- `VehicleRepository.java`: `List<VehicleEntity> findByBrand(String brand);` (TODO 5a, if ahead).
- `src/test/.../VehicleControllerTest.java`: the two test methods (TODO 4a, 4b). Imports,
  annotations and fields are given in the starter.
- Header comments reworded to "done".

Given in both: `FleetSummary` (`{"vehicleCount":4,"totalDailyRate":360}`), the private
`VehicleService.toSummaries` helper, and everything from Wednesday.

## Run

IntelliJ: open this folder, run `FleetApiApplication`. Or from this folder:

```sh
mvn clean verify
java -jar target/fleet-api-0.0.1-SNAPSHOT.jar
```

Stop the IntelliJ run before starting the JAR (both use port 8080). Stop the JAR with Ctrl+C.

## Expected

`mvn clean verify`: `Tests run: 3, Failures: 0, Errors: 0, Skipped: 0` (`contextLoads`,
`knownIdReturns200AndJson`, `unknownIdReturns404`), then `BUILD SUCCESS`. The seeder runs during
`contextLoads`, so its Hibernate lines appear in the build output. `target/` then holds
`fleet-api-0.0.1-SNAPSHOT.jar` (executable, tens of MB because it holds the app's runtime libraries, including Tomcat; test libraries are left out) and
`fleet-api-0.0.1-SNAPSHOT.jar.original` (the unrepackaged JAR with project classes and resources,
not runnable).

`java -jar`: the Spring banner, the two "created" lines, `Tomcat started on port 8080`,
`Started FleetApiApplication in ... seconds`, then `FleetSeeder: saved 4 vehicles to H2`.

| Request | Status | Body |
|---|---|---|
| `GET /vehicles/T-301` | 200 | `{"id":"T-301","brand":"Volvo","year":2020,"dailyRate":200}` |
| `GET /vehicles/X-999` | 404 | empty |
| `GET /vehicles` | 200 | `[{"id":"C-201","brand":"Toyota","year":2022,"dailyRate":60},{"id":"T-301","brand":"Volvo","year":2020,"dailyRate":200},{"id":"E-401","brand":"Tesla","year":2024,"dailyRate":75},{"id":"S-501","brand":"Segway","year":2023,"dailyRate":25}]` (vehicles may appear in any order) |
| `GET /fleet/summary` | 200 | `{"vehicleCount":4,"totalDailyRate":360}` |
| If ahead: `GET /vehicles?brand=Volvo` | 200 | `[{"id":"T-301","brand":"Volvo","year":2020,"dailyRate":200}]` |
| If ahead: `GET /vehicles?brand=Ford` | 200 | `[]` (a search that finds nothing still succeeded) |

The brand match is exact: `?brand=volvo` also returns `[]`.

Check `java -version` and use the course JDK 21 from File > Project Structure > SDKs. A runtime
older than Java 21 cannot load the application's Java 21 classes.

## Week 14 handoff

The same JAR runs on EC2 with Amazon Corretto 21: `java -jar fleet-api-0.0.1-SNAPSHOT.jar`.
Checks against that process: the three routes above with 200, and `X-999` with 404.
