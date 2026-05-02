package com.example.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "library")
public class Library {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String description;
    private String status;

    @Temporal(TemporalType.DATE)
    private Date date;

    public Library() {}

    public Library(String name, String description, String status, Date date) {
        this.name = name;
        this.description = description;
        this.status = status;
        this.date = date;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public Date getDate() { return date; }

    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setStatus(String status) { this.status = status; }
    public void setDate(Date date) { this.date = date; }
}
