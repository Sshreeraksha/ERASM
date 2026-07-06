package com.erasm.erasm.controller;


import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.erasm.erasm.entity.Event;
import com.erasm.erasm.service.EventService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/events")
public class EventController {


    private final EventService eventService;



    public EventController(EventService eventService) {

        this.eventService = eventService;

    }



    @PostMapping
    public Event createEvent(@Valid @RequestBody Event event) {

        return eventService.createEvent(event);

    }



    @GetMapping
    public List<Event> getAllEvents() {

        return eventService.getAllEvents();

    }

    @PutMapping("/{id}")
    public Event updateEvent(
            @PathVariable Long id,
            @RequestBody Event event) {

        return eventService.updateEvent(id, event);

    }
    
    @DeleteMapping("/{id}")
    public String deleteEvent(@PathVariable Long id) {

        eventService.deleteEvent(id);

        return "Event deleted successfully";

    }

}