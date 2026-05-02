package com.fsadendexam.entity;

import java.util.Date;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        ClientDemoBookingDAO dao = new ClientDemoBookingDAO();

        // ─── INSERT ─────────────────────────────────────────────────────────────
        System.out.println("=== INSERTING RECORDS ===");
        ClientDemoBooking b1 = new ClientDemoBooking("Alice Johnson", "CONFIRMED", new Date());
        ClientDemoBooking b2 = new ClientDemoBooking("Bob Smith",    "PENDING",   new Date());
        ClientDemoBooking b3 = new ClientDemoBooking("Carol White",  "CANCELLED", new Date());

        dao.save(b1);
        dao.save(b2);
        dao.save(b3);

        // ─── FIND ALL ───────────────────────────────────────────────────────────
        System.out.println("\n=== ALL BOOKINGS (HQL: FROM ClientDemoBooking) ===");
        List<ClientDemoBooking> all = dao.findAll();
        all.forEach(System.out::println);

        // ─── FIND BY STATUS ─────────────────────────────────────────────────────
        System.out.println("\n=== BOOKINGS WITH STATUS = PENDING ===");
        List<ClientDemoBooking> pending = dao.findByStatus("PENDING");
        pending.forEach(System.out::println);

        // ─── UPDATE ─────────────────────────────────────────────────────────────
        System.out.println("\n=== UPDATING RECORD ID=1 ===");
        b1.setId(1);
        b1.setStatus("COMPLETED");
        dao.update(b1);

        // ─── FIND BY ID ─────────────────────────────────────────────────────────
        System.out.println("\n=== FIND BY ID = 1 ===");
        ClientDemoBooking found = dao.findById(1);
        System.out.println(found);

        // ─── DELETE ─────────────────────────────────────────────────────────────
        System.out.println("\n=== DELETING RECORD ID=3 ===");
        dao.delete(3);

        // ─── FINAL LIST ─────────────────────────────────────────────────────────
        System.out.println("\n=== FINAL BOOKINGS ===");
        dao.findAll().forEach(System.out::println);

        HibernateUtil.shutdown();
    }
}
