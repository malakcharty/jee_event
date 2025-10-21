package com.community.events.entities;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import java.util.HashSet;
import java.util.Set;

@Entity
@DiscriminatorValue("ORGANIZER")
public class Organizer extends User {
    public Organizer() { super(); }
    @OneToMany(mappedBy = "organizer", fetch = FetchType.LAZY)
    private Set<Event> events = new HashSet<>();
}
