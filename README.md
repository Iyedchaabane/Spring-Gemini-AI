# Spring Gemini AI

This project demonstrates the integration of Spring Boot with Google's Gemini AI using the Spring AI framework.

## Prerequisites

Before running the application, ensure you have the following installed:
- **Java 21**
- **Maven**
- **Google Gemini AI API Key**

> [!IMPORTANT]
> You must have an API key from [Google AI Studio](https://aistudio.google.com/) to use this application.

## Configuration

The application requires a Gemini AI API key. You can provide it by setting an environment variable:

```bash
export GOOGLE_GENAI_API_KEY=your_api_key_here
```

Alternatively, you can update the `src/main/resources/application.yaml` file:

```yaml
spring:
  ai:
    google:
      genai:
        api-key: ${GOOGLE_GENAI_API_KEY}
```

## Running the Application

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd spring-gemini-ai
   ```

2. Build the project:
   ```bash
   mvn clean install
   ```

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The application will start on port `9191` by default.

## API Usage

### Chat Endpoint

- **URL**: `/api/ai/chat`
- **Method**: `GET`
- **Query Parameter**: `message` (The prompt for Gemini AI)

**Example Request**:
```bash
curl "http://localhost:9191/api/ai/chat?message=Hello+Gemini"
```

### Swagger Documentation

You can access the API documentation and test the endpoints via Swagger UI:
- [http://localhost:9191/swagger-ui/index.html](http://localhost:9191/swagger-ui/index.html)
