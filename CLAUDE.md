# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Mobius Agent is a Spring Boot 3.5-based web application that provides an AI agent platform for collaborative conversations. The application features:

- **Nexus**: The main hub where users can view and manage "Pylons" (conversation spaces)
- **Pylon**: Individual conversation spaces where users interact with AI agents using streaming responses
- **Korean UI**: Primary user interface is in Korean (한국어)

## Technology Stack

- **Backend**: Spring Boot 3.5.7, Java 17
- **Database**: PostgreSQL with Spring Data JPA
- **QueryDSL**: Enabled for type-safe queries (generated to `build/generated/querydsl`)
- **Frontend**: Vanilla JavaScript with Server-Sent Events (SSE) for streaming
- **Build Tool**: Gradle
- **Timezone**: Asia/Seoul (hardcoded in application)

## Development Commands

### Build and Run
```bash
# Build the project
./gradlew build

# Run the application (starts on port 1993)
./gradlew bootRun

# Clean build artifacts (including QueryDSL generated code)
./gradlew clean

# Run tests
./gradlew test

# Run a single test class
./gradlew test --tests "com.agent.mobius.nexus.MobiusAgentApplicationTests"
```

### Database
The application connects to PostgreSQL on startup. Development profile uses:
- Host: 211.48.64.197:5432
- Database: mobius_agent
- Username: mobius
- **Note**: Database credentials are in `application.yml` under the `dev` profile

## Architecture

### Backend Structure

The Java package structure follows a feature-based organization:

```
com.agent.mobius/
├── MobiusAgentApplication.java    # Main application class
├── adm/                            # Admin-related features
├── api/                            # API controllers and DTOs
├── common/                         # Shared utilities and configurations
└── home/                           # Home-related features
    ├── nexus/                      # Nexus (pylon gallery) functionality
    └── pylons/                     # Pylon (chat room) functionality
```

**Key Configuration**:
- JPA Auditing: Enabled via `@EnableJpaAuditing`
- Scheduling: Enabled via `@EnableScheduling`
- Physical naming strategy: Uses standard Hibernate naming (preserves exact column names)

### Frontend Structure

```
src/main/resources/static/
├── views/                          # HTML pages
│   ├── login.html                  # User authentication
│   ├── signup.html                 # User registration
│   ├── nexus.html                  # Pylon gallery/hub
│   └── pylon.html                  # Individual chat interface
├── js/
│   ├── common/
│   │   ├── api.js                  # Centralized API client with JWT handling
│   │   ├── modal.js                # Modal component management
│   │   └── util.js                 # Utility functions
│   ├── nexus.js                    # Nexus page logic (pylon CRUD)
│   ├── pylon.js                    # Pylon page logic (chat, agents)
│   ├── messages.js                 # Message rendering
│   ├── markdown.js                 # Markdown processing
│   └── pylon-images.js             # Random image selection
└── css/                            # Styling (root, nexus, pylon, form, modals)
```

### API Authentication

The frontend uses JWT-based authentication:
- Access tokens stored in `localStorage` as `access_token`
- Token refresh via `X-New-Access-Token` response header
- All authenticated requests include `Authorization: Bearer <token>` header
- Implemented in `api.js` with automatic token refresh handling

### Streaming Architecture

The application uses Server-Sent Events (SSE) for streaming AI responses:

1. Client sends POST to `/api/v1/pylon/stream/claude` with message
2. Server opens SSE stream with `Accept: text/event-stream`
3. Frontend processes stream in real-time (see `pylon.js:processStream`)
4. Messages rendered progressively using markdown parser

**Key Frontend Components**:
- `sendStreamMessage()`: Initiates streaming chat messages
- `processStream()`: Handles SSE response parsing
- `createMessage()`: Renders messages in chat container
- Loading states managed with intervals during stream connection

### Pylon Workflow

1. **Nexus (Gallery)**:
   - Users view all available Pylons
   - Can create, edit, delete, and search Pylons
   - Each Pylon has: title, description, type (GENERAL/PLAN), image, stats

2. **Pylon (Chat Room)**:
   - Users add agents to the Pylon
   - Agent introduces itself on first addition
   - Users send messages and receive streaming AI responses
   - Messages support markdown rendering

## QueryDSL Integration

- Generated Q-classes are placed in `build/generated/querydsl`
- This directory is added to source sets automatically
- Run `./gradlew clean` to regenerate Q-classes when entity models change

## Session Configuration

- Session timeout: 12 hours
- Session-based authentication expected (in addition to JWT)
- Max HTTP header size: 400,000 bytes (increased for large tokens)

## Important Notes

- **Active Profile**: Default is `dev` (see `application.yml`)
- **Port**: Application runs on port 1993
- **Static Resources**: Served from `/src/main/resources/static`
- **View Resolution**: HTML files have `.html` suffix (configured in Spring MVC)
- **File Uploads**: Enabled, max size 100MB per file/request
- **Database Credentials**: Currently hardcoded in `application.yml` - consider externalizing for production
