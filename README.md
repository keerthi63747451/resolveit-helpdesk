# ResolveIT - Helpdesk Ticket System

A web application where employees raise tickets and track their status.

![Dashboard](dashboard.png)

## Features
- Raise a ticket with priority
- View all tickets
- Update ticket status
- Assign tickets (API)
- Dashboard with status counts

## Tech Stack
Java 17, Spring Boot, Spring Data JPA, MySQL, HTML, Bootstrap, JavaScript, Postman

## How to Run
1. Create a MySQL database named `resolveit` with `users`, `tickets` and `comments` tables
2. Add one user to the `users` table
3. Set your MySQL password in `application.properties`
4. Run `ResolveitApplication.java`
5. Open http://localhost:8080

## Upcoming
- Search and filter
- Comments
- Role-based login
