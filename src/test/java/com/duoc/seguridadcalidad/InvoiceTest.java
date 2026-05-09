package com.duoc.seguridadcalidad;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InvoiceTest {

    @Test
    void noArgsConstructor_initializesEmptyItemList() {
        Invoice inv = new Invoice();
        assertNotNull(inv.getItems());
        assertTrue(inv.getItems().isEmpty());
        assertNull(inv.getId());
        assertNull(inv.getAppointmentId());
        assertNull(inv.getIssueDate());
    }

    @Test
    void allArgsConstructor_setsAllFields() {
        LocalDate date = LocalDate.of(2026, 5, 3);
        BigDecimal vatRate = new BigDecimal("19");
        BigDecimal subtotal = new BigDecimal("100");
        BigDecimal vatAmount = new BigDecimal("19");
        BigDecimal total = new BigDecimal("119");
        InvoiceLineItem item = new InvoiceLineItem();
        List<InvoiceLineItem> items = Arrays.asList(item);

        Invoice inv = new Invoice(1L, 5L, date, vatRate, subtotal, vatAmount, total, "Pago al contado", items);

        assertEquals(1L, inv.getId());
        assertEquals(5L, inv.getAppointmentId());
        assertEquals(date, inv.getIssueDate());
        assertEquals(vatRate, inv.getVatRate());
        assertEquals(subtotal, inv.getSubtotal());
        assertEquals(vatAmount, inv.getVatAmount());
        assertEquals(total, inv.getTotal());
        assertEquals("Pago al contado", inv.getNotes());
        assertEquals(1, inv.getItems().size());
    }

    @Test
    void settersAndGetters_workCorrectly() {
        Invoice inv = new Invoice();
        LocalDate date = LocalDate.now();
        List<InvoiceLineItem> items = new ArrayList<>();
        items.add(new InvoiceLineItem());

        inv.setId(10L);
        inv.setAppointmentId(20L);
        inv.setIssueDate(date);
        inv.setVatRate(BigDecimal.valueOf(19));
        inv.setSubtotal(BigDecimal.valueOf(200));
        inv.setVatAmount(BigDecimal.valueOf(38));
        inv.setTotal(BigDecimal.valueOf(238));
        inv.setNotes("test");
        inv.setItems(items);

        assertEquals(10L, inv.getId());
        assertEquals(20L, inv.getAppointmentId());
        assertEquals(date, inv.getIssueDate());
        assertEquals(BigDecimal.valueOf(19), inv.getVatRate());
        assertEquals(BigDecimal.valueOf(200), inv.getSubtotal());
        assertEquals(BigDecimal.valueOf(38), inv.getVatAmount());
        assertEquals(BigDecimal.valueOf(238), inv.getTotal());
        assertEquals("test", inv.getNotes());
        assertEquals(1, inv.getItems().size());
    }
}
