package org.example.weddingorganizer.visitor;

import org.example.weddingorganizer.model.*;

public class EventSummaryVisitor implements EventVisitor {

    private double totalBudget = 0.0;
    private double paidBudget = 0.0;
    private double remainingBudget = 0.0;
    private int totalGuests = 0;
    private int totalVendors = 0;
    private int totalImages = 0;

    @Override
    public void visit(EventZone zone) {
    }

    @Override
    public void visit(ExpenseItem expense) {
        totalBudget += expense.getAmount();
        if (expense.isPaid()) {
            paidBudget += expense.getAmount();
        } else {
            remainingBudget += expense.getAmount();
        }
    }

    @Override
    public void visit(GuestGroup guestGroup) {
        totalGuests += guestGroup.getGuestCount();
    }

    @Override
    public void visit(VendorContact vendor) {
        totalVendors++;
    }

    @Override
    public void visit(MoodboardImage image) {
        totalImages++;
    }

    public double getTotalBudget() { return totalBudget; }
    public double getPaidBudget() { return paidBudget; }
    public double getRemainingBudget() { return remainingBudget; }
    public int getTotalGuests() { return totalGuests; }
    public int getTotalVendors() { return totalVendors; }
    public int getTotalImages() { return totalImages; }
}