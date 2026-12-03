# SunGrid — Solar Website & Lead Engine

Spring Boot + Thymeleaf rooftop solar estimator and lead-management application.

## Run locally
1. Install JDK 17+ and Maven.
2. Run `mvn spring-boot:run`.
3. Open http://localhost:8080.
4. Draw a roof on the Estimate page, calculate, then submit a callback request.
5. Sales pipeline: http://localhost:8080/login (demo `sales` / `Sales@123`).
6. Admin CMS: sign in as `admin` / `Admin@123`, then visit `/admin/pages`.

The starter uses file-backed H2 for a frictionless demo. To use MySQL, replace datasource properties in `application.properties` with your database URL, username and password. Do not commit real credentials.

## Estimate assumptions
The starter uses editable defaults: 80% usable roof area, 2 m² per panel, 550 W per panel, 120 kWh/month per kW, ₹65,000/kW and ₹8/kWh. These are illustrative assumptions and must be calibrated with the provider's actual pricing and local conditions.

## Team workflow
See `TEAM_WORKFLOW.md` for file ownership, branch names, commit sequences and merge order. Keep `pom.xml`, `application.properties`, `SecurityConfig.java`, domain entities and repositories owned by Contributor 1 to minimize collisions.

## Backend Architecture

The application is built using Java and Spring Boot.

### Main Components
- config: Application and security configuration.
- domain: Core entities such as Lead, RoofEstimate, PricingRule, and ContentPage.
- repository: Spring Data JPA repositories.
- web: Authentication and controller endpoints.
- resources/templates: Thymeleaf HTML templates.

### Authentication
The application uses Spring Security with role-based access.

Demo credentials:
- Sales: sales / Sales@123
- Admin: admin / Admin@123

These credentials are for local development only.