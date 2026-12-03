# PS07 Solar Website and Lead Engine

Full-stack end-term project for a solar website and lead-management workflow.

## Lead management

The lead workflow connects customer enquiries to roof estimates and gives the
sales team a searchable pipeline:

- Validates lead names, email addresses, phone numbers, and estimate IDs.
- Uses a hidden website field as a honeypot to reject simple spam submissions.
- Saves leads with their associated roof estimate and starts them in the `NEW`
  pipeline stage.
- Supports searching leads by customer name or email and updating their
  pipeline stage.

## Endpoints

| Method | Path | Purpose |
| --- | --- | --- |
| `POST` | `/api/leads` | Submit a lead as JSON. Required fields include `fullName`, `email`, `phone`, and `estimateId`; `city`, `message`, and the honeypot `website` are optional. |
| `GET` | `/api/leads?q={query}` | List leads, or search by name or email when `q` is provided. |
| `PATCH` | `/api/leads/{id}/stage` | Update a lead's stage with a JSON body such as `{"stage":"CONTACTED"}`. |
| `GET` | `/sales/leads` | Open the sales pipeline; the optional `q` query parameter searches by name or email. |
| `POST` | `/sales/leads/{id}/stage` | Update a lead's stage from the sales page. |

Lead submissions return `201 Created` with the new lead ID and stage. Invalid
requests return a client error; missing leads or estimates return `404 Not
Found`.

## Tests

Lead validation and service behavior are covered by tests under
`src/test/java/com/solar/leadengine/leads/`. Run them with the build tool
configured by the complete project checkout.
