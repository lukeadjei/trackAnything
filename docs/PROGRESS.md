# Progress

Last updated: 2026-12-26

## Current step
Step 0: environment setup. Not started.

- [x] Install a JDK 21 and check `java -version` and `javac -version`
- [ ] Install the VS Code extensions: Extension Pack for Java, Spring Boot Extension Pack
- [x] Install Docker Desktop and check `docker --version`
- [ ] Create the git repo and put CLAUDE.md and docs/ in it, with a .gitignore
- [x] Generate the backend skeleton at start.spring.io (Maven, Java 21, dependency Spring Web only for now) and unzip it into backend/
- [ ] Set the JAVA_HOME environment variable to the JDK folder, then restart VS Code
- [ ] Run `./mvnw spring-boot:run` and see it start

At step 4, create a free Supabase project and add the dependencies Spring Data JPA, PostgreSQL Driver, and OAuth2 Resource Server (for checking Supabase tokens). Without a database configured, the app fails to start with the first two.

## Done
- Design and plan finished (see docs/PLAN.md). Database and login moved to Supabase on 2026-12-26.

## Next
Step 1: project skeleton and one endpoint.

## Notes and problems
None yet.
