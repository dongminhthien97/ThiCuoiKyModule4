
Spring Boot MVC CRUD with AJAX Modal (A + 1 configuration)

Features:
- Gradle build
- MySQL configuration (edit src/main/resources/application.properties)
- Entities: Category (10 fields), Product (10-ish fields) including createdAt/updatedAt timestamps
- DTO with validation for Product
- CRUD via REST endpoints and modal using AJAX (fetch)
- Paging on product list (5 per page)
- Seed SQL: sql/seed-data.sql

Run:
1. Create DB `demo_app` and update application.properties credentials.
2. (Optional) run sql/seed-data.sql to insert seed data.
3. Import project into IDE and run DemoApplication.
