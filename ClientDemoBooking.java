package com.fsadendexam.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "client_demo_booking")
@NamedQueries({
    @NamedQuery(
        name = "ClientDemoBooking.findAll",
        query = "FROM ClientDemoBooking"
    ),
    @NamedQuery(
        name = "ClientDemoBooking.findById",
        query = "FROM ClientDemoBooking c WHERE c.id = :id"
    ),
    @NamedQuery(
        name = "ClientDemoBooking.findByName",
        query = "FROM ClientDemoBooking c WHERE c.name = :name"
    ),
    @NamedQuery(
        name = "ClientDemoBooking.findByStatus",
        query = "FROM ClientDemoBooking c WHERE c.status = :status"
    ),
    @NamedQuery(
        name = "ClientDemoBooking.findByDate",
        query = "FROM ClientDemoBooking c WHERE c.date = :date"
    )
})
public class ClientDemoBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Temporal(TemporalType.DATE)
    @Column(name = "date", nullable = false)
    private Date date;

    // Default Constructor
    public ClientDemoBooking() {
    }

    // Parameterized Constructor
    public ClientDemoBooking(String name, String status, Date date) {
        this.name = name;
        this.status = status;
        this.date = date;
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "ClientDemoBooking{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", status='" + status + '\'' +
                ", date=" + date +
                '}';
    }
}
