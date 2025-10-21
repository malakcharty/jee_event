package com.community.events.services;
import com.community.events.entities.Event;
import com.community.events.enums.EventStatus;
import java.time.LocalDateTime;
import java.util.List;
public interface IServiceEvent {
    Event create(Event event);
    Event get(Long id);
    List<Event> all();
    Event update(Event event);
    void delete(Long id);

    List<Event> byStatus(EventStatus status);
    List<Event> byCategory(Long categoryId);
    List<Event> byVenue(Long venueId);
    List<Event> byOrganizer(Long organizerId);
    List<Event> between(LocalDateTime start, LocalDateTime end);
}
