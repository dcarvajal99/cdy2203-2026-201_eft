package com.duoc.seguridadcalidad;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class AppointmentTest {

    @Test
    void noArgsConstructor_createsEmptyAppointment() {
        Appointment a = new Appointment();
        assertNull(a.getId());
        assertNull(a.getPatientId());
        assertNull(a.getDate());
        assertNull(a.getTime());
        assertNull(a.getReason());
        assertNull(a.getVeterinarian());
    }

    @Test
    void allArgsConstructor_setsAllFields() {
        LocalDate date = LocalDate.of(2026, 5, 3);
        LocalTime time = LocalTime.of(10, 30);
        Appointment a = new Appointment(1L, 7L, date, time, "Control", "Dr. Pedro");

        assertEquals(1L, a.getId());
        assertEquals(7L, a.getPatientId());
        assertEquals(date, a.getDate());
        assertEquals(time, a.getTime());
        assertEquals("Control", a.getReason());
        assertEquals("Dr. Pedro", a.getVeterinarian());
    }

    @Test
    void settersAndGetters_workCorrectly() {
        Appointment a = new Appointment();
        LocalDate date = LocalDate.of(2026, 6, 1);
        LocalTime time = LocalTime.of(15, 0);

        a.setId(99L);
        a.setPatientId(42L);
        a.setDate(date);
        a.setTime(time);
        a.setReason("Vacunacion");
        a.setVeterinarian("Dra. Maria");

        assertEquals(99L, a.getId());
        assertEquals(42L, a.getPatientId());
        assertEquals(date, a.getDate());
        assertEquals(time, a.getTime());
        assertEquals("Vacunacion", a.getReason());
        assertEquals("Dra. Maria", a.getVeterinarian());
    }
}
