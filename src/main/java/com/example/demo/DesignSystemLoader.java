package com.example.demo;

import java.util.List;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1) // Load design system before other documents
public class DesignSystemLoader implements CommandLineRunner {

    private final VectorStore vectorStore;

    public DesignSystemLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @Override
    public void run(String... args) {
        List<Document> designSystemDocs = List.of(
            // Color System
            new Document("Ollca Design System - Primary Color: Blue (#0066CC or rgb(0, 102, 204)). Use this as the primary brand color for buttons, links, and primary actions."),
            new Document("Ollca Design System - Secondary Color: Dark Blue (#003366 or rgb(0, 51, 102)). Use for hover states and secondary elements."),
            new Document("Ollca Design System - Background Color: White (#FFFFFF) for main backgrounds, Light Gray (#F5F5F5) for section backgrounds."),
            new Document("Ollca Design System - Text Colors: Primary text is Dark Gray (#333333), Secondary text is Medium Gray (#666666)."),
            
            // Typography
            new Document("Ollca Design System - Font Family: Use 'Inter' or 'Roboto' as the primary font family. Headings use font-weight 600-700, body text uses font-weight 400."),
            new Document("Ollca Design System - Typography Scale: H1 is 32px, H2 is 24px, H3 is 20px, Body text is 16px, Small text is 14px."),
            new Document("Ollca Design System - Line Height: Headings use 1.2, Body text uses 1.5 for readability."),
            
            // Spacing
            new Document("Ollca Design System - Spacing System: Use 8px base unit. Common spacing: 8px, 16px, 24px, 32px, 48px, 64px."),
            new Document("Ollca Design System - Section Padding: Sections typically have 32px vertical padding and 24px horizontal padding."),
            
            // Buttons
            new Document("Ollca Design System - Primary Button: Blue background (#0066CC), white text, 12px horizontal padding, 8px vertical padding, border-radius 4px, font-weight 600."),
            new Document("Ollca Design System - Button States: Hover state uses darker blue (#003366), active state uses even darker (#001F33)."),
            new Document("Ollca Design System - Button Height: Standard button height is 40px for primary actions, 36px for secondary actions."),
            
            // Components
            new Document("Ollca Design System - Section Component: Sections contain a title/heading, description text, and action buttons. Use consistent spacing between elements (16px-24px)."),
            new Document("Ollca Design System - Card Component: Cards have white background, subtle shadow, border-radius 8px, padding 24px."),
            
            // Layout
            new Document("Ollca Design System - Container Width: Maximum content width is 1200px, centered with auto margins."),
            new Document("Ollca Design System - Grid System: Use 12-column grid with 24px gutters between columns.")
        );
        
        vectorStore.add(designSystemDocs);
        System.out.println("Design system loaded into VectorStore (" + designSystemDocs.size() + " documents).");
    }
}
