# Four-person GitHub workflow (low-conflict ownership)

The repository currently has only a README. Treat `main` as the integration branch and create the shared Spring Boot scaffold once before parallel work.

## Ownership boundaries

| Contributor | Branch | Owns these paths |
|---|---|---|
| 1 — Foundation & data | `feature/foundation` | `pom.xml`, `.gitignore`, `application.properties`, `SolarLeadEngineApplication.java`, `config/**`, `domain/**`, `repository/**`, `web/AuthController.java`, database setup/docs |
| 2 — Public site & estimator | `feature/estimator-site` | `estimate/**`, `web/PublicPageController.java`, `templates/index.html`, `templates/services.html`, `templates/projects.html`, `templates/estimate.html`, `static/css/site.css`, `static/js/estimator.js` |
| 3 — Lead capture & sales CRM | `feature/sales-crm` | `leads/**`, `templates/sales/**`, lead-related tests |
| 4 — CMS & SEO | `feature/cms-seo` | `cms/**`, `templates/content/**`, `templates/admin/**`, sitemap tests |

**Important:** Contributor 1 must merge the shared foundation first. Contributors 2–4 should branch from the updated `main` after that merge. Do not let all four independently create or edit `pom.xml`, `application.properties`, shared entities, repository interfaces, `SecurityConfig.java`, or the same template/CSS/JS files.

## Shared contracts (do not rename without team agreement)

- Estimate API: `POST /api/estimates`
  - Request: `{"roofAreaSqM":120.0,"polygonJson":"{...GeoJSON geometry...}"}`
  - Response: `{"id":1,"roofAreaSqM":120.0,"panelCount":48,"systemSizeKw":26.4,"monthlyGenerationKwh":3168.0,"estimatedCost":1716000.0,"monthlySavings":25344.0}`
- Lead API: `POST /api/leads`
  - Request: `{"fullName":"Asha","email":"asha@example.com","phone":"9876543210","city":"Agra","message":"Call after 5","estimateId":1,"website":""}`
  - Response: `{"id":1,"stage":"NEW"}`
- Stage API: `PATCH /api/leads/{id}/stage` with `{"stage":"CONTACTED"}`.
- Pipeline stages: `NEW`, `CONTACTED`, `SITE_VISIT`, `PROPOSAL_SENT`, `WON`, `LOST`.
- CMS: `GET /content/{slug}`, admin routes `/admin/pages`.
- Sitemap: `GET /sitemap.xml`.

Contributor 2 and 3 depend on Contributor 1's entity/repository names. Contributor 4 depends on `ContentPage` and `ContentPageRepository`.

## Exact branch and commit sequence

### Contributor 1 — Foundation & data model
1. `git switch main && git pull origin main`
2. `git switch -c feature/foundation`
3. Add build/dependency and ignore files: `pom.xml`, `.gitignore`.
   - Commit: `chore: initialize Spring Boot project and dependencies`
4. Add app entry point and runtime properties.
   - Commit: `chore: configure application and local H2 database`
5. Add domain entities and `PipelineStage`.
   - Commit: `feat: add solar estimate lead pricing and content entities`
6. Add repositories.
   - Commit: `feat: add JPA repositories for core entities`
7. Add security and login controller.
   - Commit: `feat: secure sales and admin routes with role-based login`
8. Add README setup notes if needed.
   - Commit: `docs: document local setup and demo accounts`
9. Push and open PR to `main`; merge this PR first.

### Contributor 2 — Public site & roof estimator
1. Wait until Contributor 1's PR is merged.
2. `git switch main && git pull origin main`
3. `git switch -c feature/estimator-site`
4. Add estimate request/response DTOs and service.
   - Commit: `feat: implement roof sizing generation cost and savings estimator`
5. Add estimate REST endpoint and estimate page controller.
   - Commit: `feat: expose roof estimate API and page route`
6. Add public page controller and marketing pages.
   - Commit: `feat: build responsive solar marketing and project pages`
7. Add roof map, polygon drawing, area calculation and estimate display.
   - Commit: `feat: add interactive roof drawing and estimate form`
8. Add styling and responsive polish.
   - Commit: `style: polish responsive SunGrid public experience`
9. Push and open PR.

### Contributor 3 — Lead capture & sales CRM
1. Wait until Contributor 1's PR is merged.
2. `git switch main && git pull origin main`
3. `git switch -c feature/sales-crm`
4. Add lead DTO and validation/honeypot handling.
   - Commit: `feat: validate and protect lead submissions`
5. Add lead service with estimate snapshot relationship.
   - Commit: `feat: persist estimate-backed leads`
6. Add lead API and pipeline stage endpoint.
   - Commit: `feat: expose lead capture and pipeline stage APIs`
7. Add sales controller and searchable pipeline view.
   - Commit: `feat: build searchable sales lead pipeline`
8. Add tests for lead creation and stage changes.
   - Commit: `test: cover lead capture and pipeline transitions`
9. Push and open PR.

### Contributor 4 — CMS & SEO
1. Wait until Contributor 1's PR is merged.
2. `git switch main && git pull origin main`
3. `git switch -c feature/cms-seo`
4. Add CMS controller and published page route.
   - Commit: `feat: add CMS page publishing and public rendering`
5. Add sitemap controller.
   - Commit: `feat: generate crawlable XML sitemap`
6. Add admin page list and editor templates.
   - Commit: `feat: build lightweight admin content editor`
7. Add CMS/sitemap tests and SEO metadata improvements.
   - Commit: `test: verify published pages and sitemap output`
8. Push and open PR.

## Merge order
1. Contributor 1 foundation
2. Contributor 2 estimator/site
3. Contributor 3 lead/CRM
4. Contributor 4 CMS/SEO

After each PR merge, everyone runs `git switch main && git pull origin main`. If a branch is behind, rebase it on latest main before opening/merging its PR:
`git fetch origin && git rebase origin/main`
Resolve only files inside your ownership boundary. Do not force-push shared branches unless the team agrees.

## Conflict prevention rules
- One owner per file. No two contributors edit the same file.
- Contributors 2–4 do not edit shared domain classes or repository interfaces; request changes from Contributor 1 instead.
- No one except Contributor 1 changes `pom.xml`, `application.properties`, or `SecurityConfig.java`.
- Keep CSS and JavaScript in separate owned files. Avoid changing global stylesheet from CRM/CMS branches; use local inline styles or ask Contributor 2 for a shared style change.
- Use pull requests, not direct pushes to `main`.
- Merge one PR at a time and run `mvn test` after every merge.
- The branches are independent after the foundation commit; this reduces conflicts but cannot mathematically guarantee zero conflicts if someone edits another person's files.
