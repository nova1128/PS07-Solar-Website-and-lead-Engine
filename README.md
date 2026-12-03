# Solar Website & Lead Engine

A full-stack rooftop solar website and lead management platform built using **Java, Spring Boot, Spring Security, Thymeleaf, and Spring Data JPA**.

The platform helps solar companies showcase their services, provide customers with rooftop solar estimates, capture potential customer leads, and manage those leads through a sales pipeline.

## Team Members & Contributions

This project is developed collaboratively by a team of four contributors, with each member responsible for a dedicated module.

| Contributor | Team Member | Contributions |
|---|---|---|
| 1 | **Kavya Agarwal** | Project foundation, Spring Boot configuration, domain entities, JPA repositories, authentication, and Spring Security |
| 2 | **Uttam Singh** | Public website, homepage, services and projects pages, interactive roof drawing, and solar estimation |
| 3 | **Kanak Pratap Singh** | Lead capture, customer enquiry management, database operations, and sales pipeline management |
| 4 | **Prayag Sharma** | Content Management System (CMS), administration features, dynamic content pages, and sitemap generation |

### Development Workflow

- Individual Git branches for each contributor.
- Independent development of assigned modules.
- Shared entities, repositories, and security configuration maintained by Contributor 1.
- Feature branches merged into the main branch after review and integration.
- Git and GitHub for collaborative version control.

## Features

### 1. Public Website
- Responsive homepage for showcasing solar solutions.
- Services and project information pages.
- Customer-friendly navigation and interface.

### 2. Solar Estimation
- Interactive roof-area selection using polygon drawing.
- Estimate rooftop area and solar panel requirements.
- Calculate estimated electricity generation.
- Calculate approximate installation cost and savings.
- Save estimate details for future reference.

### 3. Lead Management
- Capture customer details along with their solar estimates.
- Store leads in the database.
- Track customer enquiries.
- Organize leads through different sales pipeline stages.

### 4. Sales Pipeline
- NEW
- CONTACTED
- SITE_VISIT
- PROPOSAL_SENT
- WON
- LOST

### 5. Authentication and Authorization
- Spring Security-based authentication.
- Role-based access for Sales and Admin users.
- Protected sales and administration sections.
- BCrypt password encoding.

### 6. Content Management
- Manage website content through an administration interface.
- Maintain published content pages.
- Support dynamic content management.

---

**Continue the rest of your existing README from the Technology Stack section onward.** Remove the old Team Members & Responsibilities section near the bottom so the contributor details aren't repeated.
