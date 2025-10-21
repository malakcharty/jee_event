package com.community.events.entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "venues")
public class Venue {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=160)
    private String name;

    @Column(nullable=false, length=200)
    private String address;

    @Column
    private Integer capacity;

    public Venue() {}
    public Venue(Long id, String name, String address, Integer capacity) {
        this.id = id; this.name = name; this.address = address; this.capacity = capacity;
    }
    @OneToMany(mappedBy = "venue", fetch = FetchType.LAZY)
    private Set<Event> events = new HashSet<>();

    public Long getId() { return id; }                 public void setId(Long id) { this.id = id; }
    public String getName() { return name; }           public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }     public void setAddress(String address) { this.address = address; }
    public Integer getCapacity() { return capacity; }  public void setCapacity(Integer capacity) { this.capacity = capacity; }
}
