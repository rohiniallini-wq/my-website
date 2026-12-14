# SakhiSetu Frontend

This frontend follows the modules and API paths in the supplied SakhiSetu architecture PDF.

## Files
- Public pages: index.html, category.html, guidance.html, helplines.html, draft.html, about.html
- Admin pages: admin/login.html, admin/dashboard.html, admin/edit.html
- Styles: css/style.css
- Scripts: js/api.js, js/guidance.js, js/draft.js, js/quickexit.js, js/admin.js

## Run
The architecture specifies that Spring Boot serves the frontend from `src/main/resources/static/`.
Copy the contents of this folder into that `static/` directory and start the backend using:
`mvn spring-boot:run`
Then open `http://localhost:8080`.

You can preview static pages with VS Code Live Server, but API-powered features require the Spring Boot backend.

## API contract expected
Public:
- GET /api/categories
- GET /api/states
- GET /api/states/{id}/districts
- GET /api/guidance?category=DV&district=29
- GET /api/helplines?district=29
- POST /api/reports

Admin:
- POST /api/admin/login
- GET/POST/PUT/DELETE /api/admin/authorities
- GET/POST/PUT/DELETE /api/admin/helplines
- GET/POST/PUT/DELETE /api/admin/steps
- GET/POST/PUT/DELETE /api/admin/links
- GET/PUT /api/admin/reports

The admin edit page assumes REST collection endpoints and ID-based item endpoints. Match the request/response field names to your backend DTOs if they differ.

## Important
- No public user login is included.
- Complaint draft fields are not submitted to the backend.
- The category list and helpline numbers displayed are based on the architecture document.
- Do not publish authority phone numbers, addresses, legal procedures or helpline details until verified with the relevant official sources.
- Quick Exit replaces the current page with a neutral external page. It cannot guarantee removal from browser history, device logs, network logs or previously opened tabs.
- The frontend does not implement a complaint filing or grievance tracking service.


## Updated frontend notes
- Public navigation now uses a user Login page; the old Admin pages and admin navigation have been removed.
- Login/register UI sends requests to `POST /api/auth/login` and `POST /api/auth/register` with `{ name, email, password }`. The Spring Boot backend must implement these endpoints and secure password handling.
- State and district fields now accept typed values and can also use backend-provided suggestions. The guidance API receives `category`, `state`, `district`, and `districtName`; update the backend to accept the typed names when a matching database ID is unavailable.
- The interface uses a black-and-gold theme with reduced-motion-aware transitions and entrance animations.
