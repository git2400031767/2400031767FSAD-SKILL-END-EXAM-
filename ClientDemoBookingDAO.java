package com.fsadendexam.entity;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemoBookingDAO {

    // ─── CREATE ─────────────────────────────────────────────────────────────────

    public void save(ClientDemoBooking booking) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(booking);
            tx.commit();
            System.out.println("Saved: " + booking);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // ─── READ ALL (HQL) ──────────────────────────────────────────────────────────

    public List<ClientDemoBooking> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // HQL Query
            Query<ClientDemoBooking> query = session.createQuery(
                "FROM ClientDemoBooking", ClientDemoBooking.class);
            return query.getResultList();
        }
    }

    // ─── READ BY ID (HQL) ────────────────────────────────────────────────────────

    public ClientDemoBooking findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // HQL Query with named parameter
            Query<ClientDemoBooking> query = session.createQuery(
                "FROM ClientDemoBooking c WHERE c.id = :id", ClientDemoBooking.class);
            query.setParameter("id", id);
            return query.uniqueResult();
        }
    }

    // ─── READ BY NAME (HQL) ──────────────────────────────────────────────────────

    public List<ClientDemoBooking> findByName(String name) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<ClientDemoBooking> query = session.createQuery(
                "FROM ClientDemoBooking c WHERE c.name = :name", ClientDemoBooking.class);
            query.setParameter("name", name);
            return query.getResultList();
        }
    }

    // ─── READ BY STATUS (HQL) ────────────────────────────────────────────────────

    public List<ClientDemoBooking> findByStatus(String status) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<ClientDemoBooking> query = session.createQuery(
                "FROM ClientDemoBooking c WHERE c.status = :status", ClientDemoBooking.class);
            query.setParameter("status", status);
            return query.getResultList();
        }
    }

    // ─── READ BY DATE (HQL) ──────────────────────────────────────────────────────

    public List<ClientDemoBooking> findByDate(Date date) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<ClientDemoBooking> query = session.createQuery(
                "FROM ClientDemoBooking c WHERE c.date = :date", ClientDemoBooking.class);
            query.setParameter("date", date);
            return query.getResultList();
        }
    }

    // ─── UPDATE (HQL) ────────────────────────────────────────────────────────────

    public void update(ClientDemoBooking booking) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            // HQL Update
            Query query = session.createQuery(
                "UPDATE ClientDemoBooking c SET c.name = :name, c.status = :status, c.date = :date WHERE c.id = :id");
            query.setParameter("name", booking.getName());
            query.setParameter("status", booking.getStatus());
            query.setParameter("date", booking.getDate());
            query.setParameter("id", booking.getId());
            int rowsUpdated = query.executeUpdate();
            tx.commit();
            System.out.println("Rows updated: " + rowsUpdated);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // ─── DELETE (HQL) ────────────────────────────────────────────────────────────

    public void delete(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            // HQL Delete
            Query query = session.createQuery(
                "DELETE FROM ClientDemoBooking c WHERE c.id = :id");
            query.setParameter("id", id);
            int rowsDeleted = query.executeUpdate();
            tx.commit();
            System.out.println("Rows deleted: " + rowsDeleted);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
