package com.community.events.entities;

import com.community.events.enums.EventStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "events")
public class Event {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=180)
    private String title;

    @Column(length=2000)
    private String description;

    @Column(nullable=false)
    private LocalDateTime startDateTime;

    @Column(nullable=false)
    private LocalDateTime endDateTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=20)
    private EventStatus status = EventStatus.DRAFT;

    @Column
    private Integer capacity;

    @Column(precision=12, scale=2)
    private BigDecimal price;

    @ManyToOne(optional=false, fetch=FetchType.LAZY)
    @JoinColumn(name="category_id")
    private Category category;

    @ManyToOne(optional=false, fetch=FetchType.LAZY)
    @JoinColumn(name="venue_id")
    private Venue venue;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="organizer_id")
    private Organizer organizer;
    public Event() {}

    public Event(Long id, String title, String description,
                 LocalDateTime startDateTime, LocalDateTime endDateTime,
                 EventStatus status, Integer capacity, BigDecimal price,
                 Category category, Venue venue, Organizer organizer) {
        this.id = id; this.title = title; this.description = description;
        this.startDateTime = startDateTime; this.endDateTime = endDateTime;
        this.status = status; this.capacity = capacity; this.price = price;
        this.category = category; this.venue = venue; this.organizer = organizer;
    }

    public Long getId() { return id; }                           public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }                   public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }       public void setDescription(String description) { this.description = description; }
    public LocalDateTime getStartDateTime() { return startDateTime; }
    public void setStartDateTime(LocalDateTime startDateTime) { this.startDateTime = startDateTime; }
    public LocalDateTime getEndDateTime() { return endDateTime; }
    public void setEndDateTime(LocalDateTime endDateTime) { this.endDateTime = endDateTime; }
    public EventStatus getStatus() { return status; }            public void setStatus(EventStatus status) { this.status = status; }
    public Integer getCapacity() { return capacity; }            public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public BigDecimal getPrice() { return price; }               public void setPrice(BigDecimal price) { this.price = price; }
    public Category getCategory() { return category; }           public void setCategory(Category category) { this.category = category; }
    public Venue getVenue() { return venue; }                    public void setVenue(Venue venue) { this.venue = venue; }
    public Organizer getOrganizer() { return organizer; }        public void setOrganizer(Organizer organizer) { this.organizer = organizer; }
}
