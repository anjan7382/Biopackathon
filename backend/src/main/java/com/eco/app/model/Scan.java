package com.eco.app.model;

import java.time.LocalDateTime;

public class Scan {
    private String id;
    private String city;
    private LocalDateTime time;

    public Scan(String id, String city) {
        this.id = id;
        this.city = city;
        this.time = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getCity() { return city; }
    public LocalDateTime getTime() { return time; }
}
