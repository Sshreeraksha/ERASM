package com.erasm.erasm.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.erasm.erasm.entity.Event;
import com.erasm.erasm.repository.EventRepository;



@Service
public class EventService {


    private final EventRepository eventRepository;



    public EventService(EventRepository eventRepository) {

        this.eventRepository = eventRepository;

    }



    public Event createEvent(Event event) {

        return eventRepository.save(event);

    }



    public List<Event> getAllEvents() {

        return eventRepository.findAll();

    }

    public Event updateEvent(Long id, Event updatedEvent) {

        Event existingEvent = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        existingEvent.setTitle(updatedEvent.getTitle());
        existingEvent.setDescription(updatedEvent.getDescription());
        existingEvent.setDate(updatedEvent.getDate());
        existingEvent.setLocation(updatedEvent.getLocation());

        return eventRepository.save(existingEvent);

    }
    
    public void deleteEvent(Long id) {

        eventRepository.deleteById(id);

    }

}