package com.taskboard;

import javax.persistence.*;

// Hibernate: this class = one row in the "tasks" table
@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-increment
    private int id;

    @Column
    private String title;

    @Column
    private String status; // "Pending" or "Done"

    // Default values when a new Task is created
    public Task() {
        this.status = "Pending";
    }

    // --- Getters and Setters ---
    public int    getId()                    { return id; }
    public void   setId(int id)              { this.id = id; }

    public String getTitle()                 { return title; }
    public void   setTitle(String title)     { this.title = title; }

    public String getStatus()                { return status; }
    public void   setStatus(String status)   { this.status = status; }
}
