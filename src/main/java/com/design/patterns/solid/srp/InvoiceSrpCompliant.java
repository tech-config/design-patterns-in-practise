package com.design.patterns.solid.srp;

/**
 * The classes only knows about one responsibility
 */
public class InvoiceSrpCompliant {

    void calculateTotal() {
        // business logic
    }
}

class InvoiceRepository {

    void saveInvoice() {
        // persistence
    }
}

class InvoicePrinter {

    void printInvoice() {
        // presentation
    }
}
