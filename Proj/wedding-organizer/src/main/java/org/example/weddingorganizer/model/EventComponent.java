package org.example.weddingorganizer.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;
import org.example.weddingorganizer.visitor.EventVisitor;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = EventZone.class, name = "zone"),
        @JsonSubTypes.Type(value = ExpenseItem.class, name = "expense"),
        @JsonSubTypes.Type(value = GuestGroup.class, name = "guest"),
        @JsonSubTypes.Type(value = VendorContact.class, name = "vendor"),
        @JsonSubTypes.Type(value = MoodboardImage.class, name = "image")
})
public abstract class EventComponent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    public EventComponent() {}

    public EventComponent(String name) {
        this.name = name;
    }

    public abstract void accept(EventVisitor visitor);

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}