package org.example.weddingorganizer.model;

import jakarta.persistence.Entity;
import org.example.weddingorganizer.visitor.EventVisitor;

@Entity
public class MoodboardImage extends EventComponent {

    private String imageUrl;

    public MoodboardImage() {}

    public MoodboardImage(String name, String imageUrl) {
        super(name);
        this.imageUrl = imageUrl;
    }

    @Override
    public void accept(EventVisitor visitor) {
        visitor.visit(this);
    }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}