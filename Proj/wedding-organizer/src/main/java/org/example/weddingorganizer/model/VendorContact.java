package org.example.weddingorganizer.model;

import jakarta.persistence.Entity;
import org.example.weddingorganizer.visitor.EventVisitor;

@Entity
public class VendorContact extends EventComponent {

    private String category;
    private String phone;

    public VendorContact() {}

    public VendorContact(String name, String category, String phone) {
        super(name);
        this.category = category;
        this.phone = phone;
    }

    @Override
    public void accept(EventVisitor visitor) {
        visitor.visit(this);
    }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}