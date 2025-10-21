package com.community.events.services.Impl;
import com.community.events.entities.Event;
import com.community.events.enums.EventStatus;
import com.community.events.repositories.EventRepository;
import com.community.events.services.IServiceEvent;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ServiceEventImpl implements IServiceEvent {

    private final EventRepository repo;

    public ServiceEventImpl(EventRepository repo) { this.repo = repo; }

    @Override
    public Event create(Event e) { return repo.save(e); }

    @Override @Transactional(readOnly = true)
    public Event get(Long id) {
        return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Event not found: " + id));
    }

    @Override @Transactional(readOnly = true)
    public List<Event> all() { return repo.findAll(); }

    @Override
    public Event update(Event e) {
        Event x = get(e.getId());
        x.setTitle(e.getTitle());
        x.setDescription(e.getDescription());
        x.setStartDateTime(e.getStartDateTime());
        x.setEndDateTime(e.getEndDateTime());
        x.setStatus(e.getStatus());
        x.setCapacity(e.getCapacity());
        x.setPrice(e.getPrice());
        x.setCategory(e.getCategory());
        x.setVenue(e.getVenue());
        x.setOrganizer(e.getOrganizer());
        return repo.save(x);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("Event not found: " + id);
        repo.deleteById(id);
    }

    @Override @Transactional(readOnly = true)
    public List<Event> byStatus(EventStatus status) { return repo.findByStatus(status); }

    @Override @Transactional(readOnly = true)
    public List<Event> byCategory(Long categoryId) { return repo.findByCategory_Id(categoryId); }

    @Override @Transactional(readOnly = true)
    public List<Event> byVenue(Long venueId) { return repo.findByVenue_Id(venueId); }

    @Override @Transactional(readOnly = true)
    public List<Event> byOrganizer(Long organizerId) { return repo.findByOrganizer_Id(organizerId); }

    @Override @Transactional(readOnly = true)
    public List<Event> between(LocalDateTime start, LocalDateTime end) {
        return repo.findByStartDateTimeBetween(start, end);
    }
}
