package com.community.events.repositories;

import com.community.events.entities.Event;
import com.community.events.enums.EventStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByStatus(EventStatus status);
    List<Event> findByCategory_Id(Long categoryId);
    List<Event> findByVenue_Id(Long venueId);
    List<Event> findByOrganizer_Id(Long organizerId);
    List<Event> findByStartDateTimeBetween(LocalDateTime start, LocalDateTime end);
}
