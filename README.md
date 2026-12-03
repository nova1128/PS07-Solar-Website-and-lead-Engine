# PS07 Solar Website and Lead Engine

Source contribution for the PS07 full-stack end-term project. This checkout currently contains the Spring MVC content-management and sitemap files; it does not include a Maven or Gradle build file, so it is not a standalone runnable application.

## Content management

The CMS supports creating content pages, listing saved pages, and rendering published pages by URL slug.

| Method | Route | Purpose |
| --- | --- | --- |
| `GET` | `/admin/pages` | List content pages |
| `GET` | `/admin/pages/new` | Show the new-page form |
| `POST` | `/admin/pages` | Save a content page |
| `GET` | `/content/{slug}` | Render a published page |
| `GET` | `/sitemap.xml` | Return the sitemap as XML |

The sitemap includes the site's home, services, projects, and estimate routes, along with published content pages. Its absolute URL prefix is configured with `app.base-url`; the default is `http://localhost:8080`.

## Source layout

- `src/main/java/com/solar/leadengine/cms/` contains the CMS and sitemap controllers.
- `src/main/resources/templates/admin/` contains the page list and creation form.
- `src/main/resources/templates/content/` contains the published page template.

These files depend on the surrounding Spring Boot application, including `ContentPage` and `ContentPageRepository`, and use Thymeleaf templates and `/css/site.css` styling.
