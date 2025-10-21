package com.community.events.services.Impl;

import com.community.events.entities.Venue;
import com.community.events.repositories.VenueRepository;
import com.community.events.services.IServiceVenue;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ServiceVenueImpl implements IServiceVenue {

    private final VenueRepository repo;

    public ServiceVenueImpl(VenueRepository repo) { this.repo = repo; }

    @Override
    public Venue create(Venue v) { return repo.save(v); }

    @Override @Transactional(readOnly = true)
    public Venue get(Long id) {
        return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Venue not found: " + id));
    }
    @Override @Transactional(readOnly = true)
    public List<Venue> all() { return repo.findAll(); }

    @Override
    public Venue update(Venue v) {
        Venue x = get(v.getId());
        x.setName(v.getName());
        x.setAddress(v.getAddress());
        x.setCapacity(v.getCapacity());
        return repo.save(x);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("Venue not found: " + id);
        repo.deleteById(id);
    }
}
