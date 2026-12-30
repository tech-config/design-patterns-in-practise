package com.design.patterns.solid.srp;

/*
 * Single Responsibility Principle
 *
 * This class violates SRP because to many reasons to change this class
 */
public class InvoiceSrpViolation {

    double calculateTotal() {
        // business logic
        return 1.0;
    }

    void printInvoice() {
        // presentation
    }

    void saveToDatabase() {
        // persistence
    }
}
