package org.example.weddingorganizer.model;

import jakarta.persistence.Entity;
import org.example.weddingorganizer.visitor.EventVisitor;

@Entity
public class GuestGroup extends EventComponent {

    private int guestCount;
    private String dietaryNotes;

    public GuestGroup() {}

    public GuestGroup(String name, int guestCount, String dietaryNotes) {
        super(name);
        this.guestCount = guestCount;
        this.dietaryNotes = dietaryNotes;
    }

    @Override
    public void accept(EventVisitor visitor) {
        visitor.visit(this);
    }

    public int getGuestCount() { return guestCount; }
    public void setGuestCount(int guestCount) { this.guestCount = guestCount; }
    public String getDietaryNotes() { return dietaryNotes; }
    public void setDietaryNotes(String dietaryNotes) { this.dietaryNotes = dietaryNotes; }
}