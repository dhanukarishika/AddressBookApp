# AddressBookApp

BridgeLabz Spring Boot Maven assignment using a REST Controller, DTO, Model, Service interface, in-memory `ArrayList`, and JUnit tests.

## Requirements
- JDK 17 or later
- Apache Maven 3.9+ (install it first if `mvn` is not available)
- Git and GitHub account

## Build, test, run
```bash
mvn clean test
mvn spring-boot:run
```
The API listens on port `8081`. The data is stored **only in memory** and is reset when the application restarts. There is no MySQL requirement at this learning stage.

## REST endpoints
| Method | Endpoint | Action |
| --- | --- | --- |
| GET | `/addressbookservice/` | List records |
| GET | `/addressbookservice/get/{id}` | Get record by ID |
| POST | `/addressbookservice/create` | Create record |
| PUT | `/addressbookservice/update/{id}` | Update record |
| DELETE | `/addressbookservice/delete/{id}` | Delete record |

Example payload: `{"name":"Lisa","city":"Mumbai","phone":"9876543210"}`

With the app running, use another terminal:
```bash
bash curl-tests.sh
```
Expected statuses: 200 for GET/PUT/DELETE, 201 for POST, 400 for invalid input, 404 for missing ID.

## Git branching
Use `main` for the initial setup, `develop` for integration, and a fresh `feature/UC*` branch for each use case. Test with `mvn clean test` before merging into `develop`. To create an auditable sequence of commits using your own local Git identity, see `SETUP_GITHUB.md` and execute `bash replay-use-cases.sh` from the unzipped project folder **before** starting any repository manually. The replay script builds commits in separate feature branches from staged snapshots.

## Packages
- `controller`: REST API and HTTP status codes
- `dto`: request validation and response envelope
- `model`: in-memory record representation
- `service`: CRUD operations and local list management

## Notes
MySQL and JPA are referenced by the training slides for later persistence work. They are intentionally excluded from this in-memory assignment so startup is independent of a database.
