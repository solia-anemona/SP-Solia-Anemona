package org.example.weddingorganizer;

import org.example.weddingorganizer.model.*;
import org.example.weddingorganizer.visitor.EventSummaryVisitor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EventSummaryVisitorTest {

    @Test
    void testCalculateSummaryForWeddingTree() {
        EventZone root = new EventZone("Nunta Test");
        EventZone restaurant = new EventZone("Restaurant");
        restaurant.add(new ExpenseItem("Avans", 10000.0, true));
        restaurant.add(new ExpenseItem("Rest", 15000.0, false));
        restaurant.add(new GuestGroup("Familie", 10, "Standard"));
        restaurant.add(new GuestGroup("Prieteni", 15, "Vegan"));

        root.add(restaurant);
        root.add(new VendorContact("DJ Test", "Muzica", "0700111222"));
        root.add(new MoodboardImage("Flori", "https://example.com/img.jpg"));

        EventSummaryVisitor visitor = new EventSummaryVisitor();
        root.accept(visitor);

        assertEquals(25000.0, visitor.getTotalBudget(), 0.01);
        assertEquals(10000.0, visitor.getPaidBudget(), 0.01);
        assertEquals(15000.0, visitor.getRemainingBudget(), 0.01);
        assertEquals(25, visitor.getTotalGuests());
        assertEquals(1, visitor.getTotalVendors());
        assertEquals(1, visitor.getTotalImages());
    }

    @Test
    void testEmptyZoneReturnsZeros() {
        EventZone empty = new EventZone("Zona Goala");
        EventSummaryVisitor visitor = new EventSummaryVisitor();
        empty.accept(visitor);

        assertEquals(0.0, visitor.getTotalBudget(), 0.01);
        assertEquals(0, visitor.getTotalGuests());
        assertEquals(0, visitor.getTotalVendors());
        assertEquals(0, visitor.getTotalImages());
    }
}