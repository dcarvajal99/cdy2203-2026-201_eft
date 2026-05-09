package com.duoc.seguridadcalidad;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InvoiceCreateRequestTest {

    @Test
    void defaultConstructor_initializesEmptyItemList() {
        InvoiceCreateRequest req = new InvoiceCreateRequest();
        assertNotNull(req.getItems());
        assertTrue(req.getItems().isEmpty());
        assertNull(req.getIssueDate());
        assertNull(req.getVatRate());
        assertNull(req.getNotes());
    }

    @Test
    void settersAndGetters_workCorrectly() {
        InvoiceCreateRequest req = new InvoiceCreateRequest();
        LocalDate date = LocalDate.of(2026, 5, 3);
        BigDecimal vat = new BigDecimal("19");
        InvoiceLineItem item = new InvoiceLineItem();
        List<InvoiceLineItem> items = new ArrayList<>(Arrays.asList(item));

        req.setIssueDate(date);
        req.setVatRate(vat);
        req.setNotes("Notas de prueba");
        req.setItems(items);

        assertEquals(date, req.getIssueDate());
        assertEquals(vat, req.getVatRate());
        assertEquals("Notas de prueba", req.getNotes());
        assertEquals(1, req.getItems().size());
    }
}
