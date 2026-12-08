package org.example.weddingorganizer.model;

import jakarta.persistence.*;
import org.example.weddingorganizer.visitor.EventVisitor;
import java.util.ArrayList;
import java.util.List;

@Entity
public class EventZone extends EventComponent {

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<EventComponent> children = new ArrayList<>();

    public EventZone() {}

    public EventZone(String name) {
        super(name);
    }

    public void add(EventComponent component) {
        this.children.add(component);
    }

    public List<EventComponent> getChildren() {
        return children;
    }

    public void setChildren(List<EventComponent> children) {
        this.children = children;
    }

    @Override
    public void accept(EventVisitor visitor) {
        visitor.visit(this);
        for (EventComponent child : children) {
            child.accept(visitor);
        }
    }
}