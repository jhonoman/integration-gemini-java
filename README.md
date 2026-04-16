# Integrate Gemini

A Spring Boot application that provides REST API endpoints to interact with Google's Gemini AI model for text generation and multimodal content analysis.

## Features

- **Text Generation**: Generate text content using Gemini AI
- **Multimodal Analysis**: Analyze images and files with text prompts
- **RESTful API**: Simple HTTP endpoints for easy integration

## Prerequisites

- Java 17 or higher
- Gradle (or use the included Gradle wrapper)
- Google Gemini API key

## Installation

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd integrate-gemini
   ```

2. Set up your Gemini API key:
   ```bash
   export GEMINI_API_KEY=your_api_key_here
   ```
   Or create a `.env` file in the root directory with:
   ```
   GEMINI_API_KEY=your_api_key_here
   ```

## Build and Run

### Using Gradle Wrapper (Recommended)

```bash
# Build the application
./gradlew build

# Run the application
./gradlew bootRun
```

### Using Gradle (if installed globally)

```bash
# Build the application
gradle build

# Run the application
gradle bootRun
```

The application will start on `http://localhost:3000`

## API Endpoints

### GET /
Returns a simple "Hello World!" message to verify the service is running.

**Example:**
```bash
curl http://localhost:3000/
```

### POST /generate-text
Generates text content based on the provided contents.

**Request Body:**
```json
{
  "contents": [
    {
      "parts": [
        {
          "text": "Write a short story about a robot"
        }
      ]
    }
  ]
}
```

**Example:**
```bash
curl -X POST http://localhost:3000/generate-text \
  -H "Content-Type: application/json" \
  -d '{"contents":[{"parts":[{"text":"Write a short story about a robot"}]}]}'
```

**Response:**
```json
{
  "text": "Generated text content here..."
}
```

### POST /generate-file
Analyzes an uploaded file (image, document, etc.) with a text prompt.

**Parameters:**
- `prompt`: Text prompt describing what to analyze
- `file`: Multipart file upload

**Example:**
```bash
curl -X POST http://localhost:3000/generate-file \
  -F "prompt=Describe this image in detail" \
  -F "file=@path/to/your/image.jpg"
```

**Response:**
```json
{
  "result": "Analysis result here..."
}
```

## Configuration

The application can be configured via `src/main/resources/application.properties`:

- `server.port`: Server port (default: 3000)
- `gemini.api.key`: Gemini API key (set via environment variable)
- `spring.servlet.multipart.max-file-size`: Maximum file upload size (default: 50MB)
- `spring.servlet.multipart.max-request-size`: Maximum request size (default: 50MB)

## Dependencies

- Spring Boot Web Starter
- Spring Boot WebFlux Starter
- Google Gemini API

## Development

### Project Structure
```
src/
├── main/
│   ├── java/com/integrate/gemini/
│   │   ├── GeminiApplication.java          # Main application class
│   │   ├── controller/
│   │   │   └── GeminiController.java       # REST API endpoints
│   │   ├── model/                          # Data models for Gemini API
│   │   │   ├── Candidate.java
│   │   │   ├── Content.java
│   │   │   ├── GeminiRequest.java
│   │   │   ├── GeminiResponse.java
│   │   │   ├── InlineData.java
│   │   │   └── Part.java
│   │   └── service/
│   │       └── GeminiService.java          # Gemini API integration
│   └── resources/
│       └── application.properties          # Application configuration
└── test/                                   # Test files
```

### Running Tests
```bash
./gradlew test
```

## Error Handling

The API returns appropriate HTTP status codes:
- `200`: Success
- `400`: Bad Request (missing required parameters)
- `500`: Internal Server Error (API failures, file processing errors)

Error responses include a JSON object with an "error" field describing the issue.

## License

[Add your license information here]