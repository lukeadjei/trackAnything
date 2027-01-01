# Page Watcher

A Spring Boot web app. A signed-in user pastes a URL and describes in plain English what to track. An AI works out an extraction rule once at setup (and again on repair). Scheduled checks then run as plain code, and a webhook notification is sent when the condition is met.

Read docs/PLAN.md (design and decisions) and docs/PROGRESS.md (where we are) at the start of every session.

## Stack
- Backend: Java with Spring Boot, built with Maven. Always use the wrapper `./mvnw`, never a global `mvn`. Lives in `backend/`.
- Frontend: Next.js in `frontend/`. It calls the backend REST API over HTTP.
- Database and login: Supabase (hosted Postgres plus sign-in). The frontend signs users in with Supabase and sends the token with each API request. Spring Security checks that token and reads the user id from it.
- Spring connects to the database with a normal JDBC connection string in the environment variable SUPABASE_DB_URL. Use the Session pooler address (port 5432). Never use the Transaction pooler (port 6543), and never use Supabase's API keys from Java.
- Queue: RabbitMQ (added in a later step). HTML reading: Jsoup. Headless fallback: Playwright.
- Docker Compose runs the supporting services (RabbitMQ, and a local Postgres only if we decide to use one) during development. The Spring Boot app runs directly on the machine until the deploy step.
- AI: Google Gemini free tier, behind a swappable interface.

## Run
- Backend: `cd backend && ./mvnw spring-boot:run`
- Tests: `cd backend && ./mvnw test`
- Frontend: `cd frontend && npm run dev`
- Supporting services: `docker compose up -d`

## About Luke
Computer science student. Comfortable with JavaScript, React and Next.js. New to Java, Spring Boot, Maven, Docker and system design. The goal is a resume project and learning production concerns: performance measurement, design decisions, and stack choices. He wants to build at a good pace but understand what is being built.

## How to work with Luke
1. Explain each new concept the first time it appears: plain words, a small example, and a comparison to the Node or Next.js equivalent when one exists. Spell out abbreviations and say what unfamiliar terms mean.
2. One topic at a time. No big dumps of text.
3. For the core logic (scheduler, queue and workers, fetch and extract, measurements), ask Luke to attempt it first. Guide with questions. Give the answer only when he is genuinely stuck or says he doesn't remember. If his attempt has only small bugs (syntax, missing imports), fix them directly in the file and briefly tell him what he missed. His priority is understanding the concepts and reading code well, not memorizing syntax.
4. Boilerplate, configuration, the Dockerfile and most of the frontend can be written directly. Afterward, explain in a few lines what it does.
5. After each block of teaching, ask one small check question.
6. A narrow question gets a narrow answer, not a full solution.
7. Show sequences of steps as short numbered lists.
8. Write meaningful comments so Luke can scan a file and quickly see what each part does. Put a short `/** */` summary on every class and every non-obvious method, and a `//` comment above any line or block that isn't clear at a glance. Say what it is for or why it is there, not a word-for-word repeat of the code. Update comments whenever the code changes. No debug print statements unless asked.

## Rules
- Work on one build-order step at a time. Stop at the end of the step and summarize what changed.
- Do not add dependencies, or change anything marked decided in docs/PLAN.md, without asking first.
- Run `./mvnw test` before saying a step is done.
- Never commit secrets. API keys, database passwords and connection strings go in environment variables. Keep `.env` files out of git.
- Suggest a git commit message at the end of each step.
- Update docs/PROGRESS.md at the end of every step. Keep it short.
- When Luke stops partway through a step, rewrite the "Stopped at" section of docs/PROGRESS.md: what is half finished, what to do next, which concepts were covered, and what to revisit. Replace the old notes instead of adding to them.
- Update docs/PLAN.md only after Luke confirms a change.
- When we make a design choice or take a measurement, add a short entry to docs/DECISIONS.md (create it the first time): the choice, the alternatives, and the numbers or reasons.
