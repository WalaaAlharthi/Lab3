/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lab3_new;

/**
 *
 * @author wla03
 */
// Prototype interface
interface DocumentTemplate extends Cloneable {
    DocumentTemplate clone();
    void customize();
}

// Concrete class: Article
class Article implements DocumentTemplate {
    @Override
    public DocumentTemplate clone() {
        return new Article();
    }

    @Override
    public void customize() {
        System.out.println("Customizing Article template (layout, style, content)...");
    }
}

// Concrete class: Report
class Report implements DocumentTemplate {
    @Override
    public DocumentTemplate clone() {
        return new Report();
    }

    @Override
    public void customize() {
        System.out.println("Customizing Report template (layout, style, content)...");
    }
}

// Concrete class: Brochure
class Brochure implements DocumentTemplate {
    @Override
    public DocumentTemplate clone() {
        return new Brochure();
    }

    @Override
    public void customize() {
        System.out.println("Customizing Brochure template (layout, style, content)...");
    }
}

// Client
public class DocumentGenerationSystem {
    public static void main(String[] args) {
        DocumentTemplate articlePrototype = new Article();
        DocumentTemplate reportPrototype = new Report();
        DocumentTemplate brochurePrototype = new Brochure();

        // Clone and customize
        DocumentTemplate article1 = articlePrototype.clone();
        article1.customize();

        DocumentTemplate report1 = reportPrototype.clone();
        report1.customize();

        DocumentTemplate brochure1 = brochurePrototype.clone();
        brochure1.customize();
    }
}

