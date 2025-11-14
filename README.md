# C22013484_ASE_Journal


## ASE Journal Project

A digital learning journal application built with Spring Boot and Java that allows students to create, edit, soft-delete, and review reflective learning entries. The system supports entry version history and integrates access control with Spring Security.

## How to Run 

I have three application.properties
1. application-dev.properties
2. application-prod.properties
3. application-test.properties

application-test.properties makes sure that all the tests run using test profile, keeping tests independent of the other profiles

To make sure the tests use this test properties file, I've added the test annotation `@ActiveProfiles("test")`


_To run using the development profile_


- Go to the /build/libs directory, and open a command line (Windows Command prompt, Windows Terminal, Git Bash, etc).

- java -jar .\ASE_Journal_Project-0.0.1-SNAPSHOT.jar --spring.profiles.active=dev



_To run using the production profile_


- Go to the /build/libs directory, and open a command line (Windows Command prompt, Windows Terminal, Git Bash, etc).

- java -jar .\ASE_Journal_Project-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod

## Demo data

_To login as an admin_
- username = admin_user
- password = admin

_To login as a user_
- username = standard_user
- password = user

You can create your own user by clicking the register here button on the log in page

