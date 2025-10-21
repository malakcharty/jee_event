package com.community.events.services;
import com.community.events.entities.Venue;
import java.util.List;
public interface IServiceVenue {
    Venue create(Venue venue);
    Venue get(Long id);
    List<Venue> all();
    Venue update(Venue venue);
    void delete(Long id);
}
