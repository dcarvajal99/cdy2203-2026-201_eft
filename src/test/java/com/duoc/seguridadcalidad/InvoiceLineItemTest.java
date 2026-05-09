package com.duoc.seguridadcalidad;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class InvoiceLineItemTest {

    @Test
    void noArgsConstructor_createsEmptyItem() {
        InvoiceLineItem item = new InvoiceLineItem();
        assertNull(item.getId());
        assertNull(item.getType());
        assertNull(item.getDescription());
        assertNull(item.getQuantity());
        assertNull(item.getUnitPrice());
        assertNull(item.getLineTotal());
    }

    @Test
    void allArgsConstructor_setsAllFields() {
        BigDecimal unitPrice = new BigDecimal("15000");
        BigDecimal lineTotal = new BigDecimal("30000");

        InvoiceLineItem item = new InvoiceLineItem(
                1L,
                InvoiceLineItemType.SERVICE,
                "Consulta general",
                2,
                unitPrice,
                lineTotal
        );

        assertEquals(1L, item.getId());
        assertEquals(InvoiceLineItemType.SERVICE, item.getType());
        assertEquals("Consulta general", item.getDescription());
        assertEquals(2, item.getQuantity());
        assertEquals(unitPrice, item.getUnitPrice());
        assertEquals(lineTotal, item.getLineTotal());
    }

    @Test
    void settersAndGetters_workCorrectly() {
        InvoiceLineItem item = new InvoiceLineItem();
        item.setId(7L);
        item.setType(InvoiceLineItemType.MEDICATION);
        item.setDescription("Antibiotico");
        item.setQuantity(3);
        item.setUnitPrice(BigDecimal.valueOf(5000));
        item.setLineTotal(BigDecimal.valueOf(15000));

        assertEquals(7L, item.getId());
        assertEquals(InvoiceLineItemType.MEDICATION, item.getType());
        assertEquals("Antibiotico", item.getDescription());
        assertEquals(3, item.getQuantity());
        assertEquals(BigDecimal.valueOf(5000), item.getUnitPrice());
        assertEquals(BigDecimal.valueOf(15000), item.getLineTotal());
    }
}
