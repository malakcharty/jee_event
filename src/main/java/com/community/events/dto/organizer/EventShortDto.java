package com.community.events.dto.organizer;

import com.community.events.enums.EventStatus;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * DTO for {@link com.community.events.entities.Event}
 */
public class EventShortDto implements Serializable {
    private final Long id;
    private final String title;
    private final LocalDateTime startDateTime;
    private final LocalDateTime endDateTime;
    private final EventStatus status;

    public EventShortDto(Long id, String title, LocalDateTime startDateTime, LocalDateTime endDateTime, EventStatus status) {
        this.id = id;
        this.title = title;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public EventStatus getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EventShortDto entity = (EventShortDto) o;
        return Objects.equals(this.id, entity.id) &&
                Objects.equals(this.title, entity.title) &&
                Objects.equals(this.startDateTime, entity.startDateTime) &&
                Objects.equals(this.endDateTime, entity.endDateTime) &&
                Objects.equals(this.status, entity.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, startDateTime, endDateTime, status);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "id = " + id + ", " +
                "title = " + title + ", " +
                "startDateTime = " + startDateTime + ", " +
                "endDateTime = " + endDateTime + ", " +
                "status = " + status + ")";
    }
}