# Test Queries for Penpot Design Endpoint

## Basic Queries

### 1. Simple Section with Description and Button
```bash
curl -X POST http://localhost:8080/ai/penpot/design \
  -H "Content-Type: application/json" \
  -d '{"message": "I want to generate a section with a description and a button"}'
```

### 2. Section with Heading, Description, and Primary Button
```bash
curl -X POST http://localhost:8080/ai/penpot/design \
  -H "Content-Type: application/json" \
  -d '{"message": "Create a section with a heading, description text, and a blue primary button"}'
```

### 3. Hero Section
```bash
curl -X POST http://localhost:8080/ai/penpot/design \
  -H "Content-Type: application/json" \
  -d '{"message": "Generate a hero section with a large heading, subtitle description, and a call-to-action button"}'
```

## Component Variations

### 4. Card Component
```bash
curl -X POST http://localhost:8080/ai/penpot/design \
  -H "Content-Type: application/json" \
  -d '{"message": "Create a card component with white background, rounded corners, containing a title, description, and button"}'
```

### 5. Button Variations
```bash
curl -X POST http://localhost:8080/ai/penpot/design \
  -H "Content-Type: application/json" \
  -d '{"message": "Generate a primary button with blue background and white text, following Ollca design system"}'
```

### 6. Text Section
```bash
curl -X POST http://localhost:8080/ai/penpot/design \
  -H "Content-Type: application/json" \
  -d '{"message": "Create a text section with H2 heading (24px) and body text (16px) with proper spacing"}'
```

## Complex Layouts

### 7. Section with Multiple Elements
```bash
curl -X POST http://localhost:8080/ai/penpot/design \
  -H "Content-Type: application/json" \
  -d '{"message": "Generate a section with H1 heading, paragraph description, and two buttons side by side"}'
```

### 8. Feature Section
```bash
curl -X POST http://localhost:8080/ai/penpot/design \
  -H "Content-Type: application/json" \
  -d '{"message": "Create a feature section with a title, description paragraph, and a primary action button with proper Ollca spacing"}'
```

### 9. CTA Section
```bash
curl -X POST http://localhost:8080/ai/penpot/design \
  -H "Content-Type: application/json" \
  -d '{"message": "Design a call-to-action section with heading, description text, and a prominent blue button"}'
```

## Specific Design System Tests

### 10. Test Color Application
```bash
curl -X POST http://localhost:8080/ai/penpot/design \
  -H "Content-Type: application/json" \
  -d '{"message": "Create a rectangle with Ollca primary blue color (#0066CC)"}'
```

### 11. Test Typography
```bash
curl -X POST http://localhost:8080/ai/penpot/design \
  -H "Content-Type: application/json" \
  -d '{"message": "Generate text elements using Inter font, H2 size (24px) for heading and 16px body text with proper line heights"}'
```

### 12. Test Spacing
```bash
curl -X POST http://localhost:8080/ai/penpot/design \
  -H "Content-Type: application/json" \
  -d '{"message": "Create a section with proper Ollca spacing: 32px vertical padding, 24px horizontal padding, and 16px spacing between elements"}'
```

## Real-World Scenarios

### 13. Landing Page Section
```bash
curl -X POST http://localhost:8080/ai/penpot/design \
  -H "Content-Type: application/json" \
  -d '{"message": "Generate a landing page section with hero heading, description paragraph, and primary CTA button following Ollca design system"}'
```

### 14. Form Section
```bash
curl -X POST http://localhost:8080/ai/penpot/design \
  -H "Content-Type: application/json" \
  -d '{"message": "Create a form section with a title, description, and submit button using Ollca blue primary color"}'
```

### 15. Content Block
```bash
curl -X POST http://localhost:8080/ai/penpot/design \
  -H "Content-Type: application/json" \
  -d '{"message": "Design a content block with section title, body description text, and action button with proper Ollca typography and spacing"}'
```

## JSON Payloads (for Postman or other tools)

```json
{"message": "I want to generate a section with a description and a button"}
```

```json
{"message": "Create a section with a heading, description text, and a blue primary button"}
```

```json
{"message": "Generate a hero section with a large heading, subtitle description, and a call-to-action button"}
```

```json
{"message": "Create a card component with white background, rounded corners, containing a title, description, and button"}
```

```json
{"message": "Generate a primary button with blue background and white text, following Ollca design system"}
```
