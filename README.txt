# Leave and On-Call management application

This is a simple Java application for handle the team members leave requests and on call schedule.

#Technologies

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate ORM
- H2 in memory database
- HTML, CSS, JavaScript (frontend)

---

#Functions

- Calendar view to check who is the on-call person on a week
- If leave request approved and there is an overlapping on leave request and on-call by one team member
    a red sign will appear under the team member name in the calendar view
- The leave request status can't change manually, it generated randomly
- Generate Random button to generate team members and 2 weeks for every team member

- Team members view to check every member in the database

- Add Team Member view for add new members to database

- Leave Request view for check the registered request
- The Approve status is randomlz generated yet

- Create Leave Request view for register new requests
- Create Leave schedule for team members
- Start-end date conflict and overlapping checking on frontend and backend side too

---

#Unfinished function
- Delete, modify leave requests, team members
- List OnCall rotations in a different view
- Missing mappers for Entities and DTO(s)
- Calendar view is not start with Mondays
- Calendar view select month and year
- Some frontend and backend side validation like input minimum length etc.

#Setup and run


1. Clean
mvn clean install

2. Run
mvn spring-boot:run

---

#Configuration
- Because of H2 in memory database you don't need to configure the database
- The H2 Console is active, you can modify the db by yourself on the localhost:8080/h2-console
- Default configures:
- JDBC URL: jdbc:h2:mem:calendardb
- Username: usr
- Password: 1234567

---



Setup instructions
How to run the application
Any assumptions you made
Any features you did not complete
Any optional improvements you added

