package org.example.weddingorganizer.visitor;

import org.example.weddingorganizer.model.*;

public interface EventVisitor {
    void visit(EventZone zone);
    void visit(ExpenseItem expense);
    void visit(GuestGroup guestGroup);
    void visit(VendorContact vendor);
    void visit(MoodboardImage image);
}