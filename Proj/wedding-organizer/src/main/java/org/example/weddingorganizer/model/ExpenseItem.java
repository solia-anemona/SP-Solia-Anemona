package org.example.weddingorganizer.model;

import jakarta.persistence.Entity;
import org.example.weddingorganizer.visitor.EventVisitor;

@Entity
public class ExpenseItem extends EventComponent {

    private double amount;
    private boolean paid;

    public ExpenseItem() {}

    public ExpenseItem(String name, double amount, boolean paid) {
        super(name);
        this.amount = amount;
        this.paid = paid;
    }

    @Override
    public void accept(EventVisitor visitor) {
        visitor.visit(this);
    }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public boolean isPaid() { return paid; }
    public void setPaid(boolean paid) { this.paid = paid; }
}