# Penpot Design System RAG

A Spring Boot application that uses Retrieval-Augmented Generation (RAG) to generate Penpot plugin code based on the Ollca design system. The system stores design system guidelines in a PostgreSQL vector database and uses Gemini AI to generate design code that follows these guidelines.

## Features

- **Design System RAG**: Stores Ollca design system information (colors, fonts, spacing, components) in PostgreSQL with pgvector
- **AI-Powered Code Generation**: Uses Google Gemini 2.5 Flash to generate Penpot plugin API code
- **Context-Aware**: Retrieves relevant design system guidelines from vector database for each request
- **Penpot Integration**: Generates valid TypeScript/JavaScript code for Penpot plugins

## Prerequisites

- Java 21 or higher
- Maven 3.6+
- PostgreSQL 12+ with pgvector extension
- Google Gemini API key

## Setup

### 1. PostgreSQL Setup

Create a PostgreSQL database and enable the required extensions:

```sql
CREATE DATABASE rag_demo;

\c rag_demo

-- Enable required extensions
CREATE EXTENSION IF NOT EXISTS vector;
```

### 2. Configuration

Update `src/main/resources/application.properties` with your database credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/rag_demo
spring.datasource.username=your_username
spring.datasource.password=your_password
```

Set your Gemini API key as an environment variable or update the properties file:

```properties
spring.ai.google.genai.api-key=YOUR_GEMINI_API_KEY
spring.ai.google.genai.embedding.api-key=YOUR_GEMINI_API_KEY
```

## Running the Application

### Using Maven

```bash
mvn spring-boot:run
```

### Building and Running

```bash
# Build the project
mvn clean package

# Run the JAR
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

The application will start on `http://localhost:8080`

## API Endpoints

### Generate Penpot Design Code

**Endpoint:** `POST /generate-design`

**Request Body:**
```json
{
  "message": "I want to generate a section with a description and a button"
}
```

**Response:** Returns TypeScript/JavaScript code for Penpot plugin API

## Example

### Request

```bash
curl -X POST http://localhost:8080/generate-design \
  -H "Content-Type: application/json" \
  -d '{"message": "I want to generate a section with a description and a button"}'
```

### Response

The AI generates Penpot plugin code that follows the Ollca design system guidelines stored in the vector database. Here's an example output:

```typescript
const OLLCA_PRIMARY_BLUE = { r: 0, g: 102, b: 204, a: 1 }; // #0066CC
const OLLCA_WHITE = { r: 255, g: 255, b: 255, a: 1 }; // #FFFFFF
const OLLCA_LIGHT_GRAY = { r: 245, g: 245, b: 245, a: 1 }; // #F5F5F5
const OLLCA_DARK_TEXT = { r: 51, g: 51, b: 51, a: 1 }; // A common dark gray for readability

const SECTION_HORIZONTAL_PADDING = 24;
const SECTION_VERTICAL_PADDING = 32;
const SPACING_BETWEEN_ELEMENTS = 24; // Consistent spacing between elements (16px-24px, using 24px)

const H2_FONT_SIZE = 24;
const H2_LINE_HEIGHT = 1.2;
const BODY_FONT_SIZE = 16;
const BODY_LINE_HEIGHT = 1.5;

const BUTTON_HEIGHT_PRIMARY = 40;
const BUTTON_HORIZONTAL_PADDING = 12; // 12px horizontal padding
const BUTTON_CORNER_RADIUS = 4;
const BUTTON_TEXT_FONT_WEIGHT = 600;

async function createOllcaSectionWithButton() {
    // 1. Create the Section Frame
    const sectionFrame = await ui.createFrame();
    ui.setName(sectionFrame, "Ollca Section");
    ui.setX(sectionFrame, 100);
    ui.setY(sectionFrame, 100);
    ui.setWidth(sectionFrame, 600); // Example width for the section
    ui.setPadding(sectionFrame, SECTION_VERTICAL_PADDING, SECTION_HORIZONTAL_PADDING, SECTION_VERTICAL_PADDING, SECTION_HORIZONTAL_PADDING);
    ui.setFill(sectionFrame, OLLCA_LIGHT_GRAY);

    let currentYOffset = 0; // Tracks the vertical position of elements within the frame's content area (after padding)

    // 2. Create Section Title (H2)
    const titleText = await ui.createText();
    ui.setText(titleText, "Welcome to Ollca Services");
    ui.setFontSize(titleText, H2_FONT_SIZE);
    ui.setLineHeight(titleText, H2_LINE_HEIGHT);
    ui.setFontWeight(titleText, 700); // Assuming 700 (Bold) for H2
    ui.setFill(titleText, OLLCA_DARK_TEXT);
    ui.setX(titleText, 0); // Relative to frame's content area
    ui.setY(titleText, currentYOffset); // Relative to frame's content area
    ui.setWidth(titleText, ui.getWidth(sectionFrame) - 2 * SECTION_HORIZONTAL_PADDING); // Constrain width to frame's content area
    ui.setParent(titleText, sectionFrame);

    // Recalculate layout to get accurate height after setting text and font properties
    await ui.recalculateLayout(titleText);
    currentYOffset += ui.getHeight(titleText) + SPACING_BETWEEN_ELEMENTS;

    // 3. Create Description Text (Body text)
    const descriptionText = await ui.createText();
    ui.setText(descriptionText, "This section provides an overview of our services and how we can help you achieve your goals. Explore the features and benefits below to learn more about what Ollca offers.");
    ui.setFontSize(descriptionText, BODY_FONT_SIZE);
    ui.setLineHeight(descriptionText, BODY_LINE_HEIGHT);
    ui.setFill(descriptionText, OLLCA_DARK_TEXT);
    ui.setX(descriptionText, 0); // Relative to frame's content area
    ui.setY(descriptionText, currentYOffset); // Relative to frame's content area
    ui.setWidth(descriptionText, ui.getWidth(sectionFrame) - 2 * SECTION_HORIZONTAL_PADDING); // Constrain width to frame's content area
    ui.setParent(descriptionText, sectionFrame);

    await ui.recalculateLayout(descriptionText);
    currentYOffset += ui.getHeight(descriptionText) + SPACING_BETWEEN_ELEMENTS;

    // 4. Create Primary Button (as a Frame to group background and text)
    const buttonFrame = await ui.createFrame();
    ui.setName(buttonFrame, "Primary Button");
    ui.setX(buttonFrame, 0); // Relative to frame's content area
    ui.setY(buttonFrame, currentYOffset); // Relative to frame's content area
    ui.setParent(buttonFrame, sectionFrame);
    ui.setHeight(buttonFrame, BUTTON_HEIGHT_PRIMARY);
    ui.setCornerRadius(buttonFrame, BUTTON_CORNER_RADIUS);
    ui.setFill(buttonFrame, OLLCA_PRIMARY_BLUE);

    const buttonText = await ui.createText();
    ui.setText(buttonText, "Learn More");
    ui.setFontSize(buttonText, BODY_FONT_SIZE); // Using body font size for button text
    ui.setFontWeight(buttonText, BUTTON_TEXT_FONT_WEIGHT);
    ui.setFill(buttonText, OLLCA_WHITE);
    ui.setParent(buttonText, buttonFrame);

    // Recalculate layout for button text to get its natural width
    await ui.recalculateLayout(buttonText);
    const buttonTextWidth = ui.getTextWidth(buttonText);

    // Set button frame width based on text width and horizontal padding
    const buttonWidth = buttonTextWidth + 2 * BUTTON_HORIZONTAL_PADDING;
    ui.setWidth(buttonFrame, buttonWidth);

    // Center button text horizontally and vertically within the button frame
    ui.setX(buttonText, (buttonWidth - buttonTextWidth) / 2);
    ui.setY(buttonText, (BUTTON_HEIGHT_PRIMARY - ui.getHeight(buttonText)) / 2);

    // Adjust the section frame's height to fit all content plus its own top/bottom padding
    const finalContentHeight = currentYOffset + ui.getHeight(buttonFrame);
    ui.setHeight(sectionFrame, finalContentHeight + 2 * SECTION_VERTICAL_PADDING);
}

// Call the function to create the elements on the canvas
createOllcaSectionWithButton();
```

### How It Works

**The AI followed the design system guidelines stored in pgvector:**

1. **Color System**: The code uses `OLLCA_PRIMARY_BLUE` (#0066CC) for the button, which matches the design system specification: "Primary Color: Blue (#0066CC or rgb(0, 102, 204)). Use this as the primary brand color for buttons, links, and primary actions."

2. **Typography**: The code applies H2 font size (24px) and body text (16px) with proper line heights (1.2 for headings, 1.5 for body), following the design system: "Typography Scale: H1 is 32px, H2 is 24px, H3 is 20px, Body text is 16px, Small text is 14px."

3. **Spacing**: The code uses 32px vertical padding and 24px horizontal padding for sections, matching: "Section Padding: Sections typically have 32px vertical padding and 24px horizontal padding."

4. **Button Specifications**: The button follows exact specifications:
   - Height: 40px (from "Standard button height is 40px for primary actions")
   - Padding: 12px horizontal (from "12px horizontal padding")
   - Border-radius: 4px (from "border-radius 4px")
   - Font-weight: 600 (from "font-weight 600")
   - Blue background with white text (from "Blue background (#0066CC), white text")

5. **Component Structure**: The section contains a title, description, and button with proper spacing (24px between elements), following: "Sections contain a title/heading, description text, and action buttons. Use consistent spacing between elements (16px-24px)."

The RAG system retrieved these design system guidelines from the vector database and the AI model (Gemini 2.5 Flash) applied them correctly to generate the Penpot plugin code.

## Architecture

### Components

- **DesignSystemLoader**: Loads Ollca design system information into the vector store on startup
- **PenpotDesignService**: Handles RAG retrieval and code generation
- **Vector Store**: PostgreSQL with pgvector extension stores design system embeddings
- **Embedding Model**: Google Gemini `gemini-embedding-001` (768 dimensions)
- **Chat Model**: Google Gemini `gemini-2.5-flash`

### How RAG Works

1. User sends a design request
2. System retrieves relevant design system documents from vector database using semantic search
3. Retrieved context is injected into the prompt template
4. Gemini AI generates Penpot plugin code following the design system guidelines
5. Code is returned to the user

## Customizing the Design System

To update the design system, edit `src/main/java/com/example/demo/DesignSystemLoader.java` and add or modify the design system documents. The system will automatically use the updated information when generating designs.

## Testing

See `TEST_QUERIES.md` for a comprehensive list of test queries you can use to test the design generation endpoint.

## Dependencies

- Spring Boot 3.5.8
- Spring AI 1.1.2
- PostgreSQL with pgvector
- Google Gemini API (for embeddings and chat)

## License

This project is for demonstration purposes.
