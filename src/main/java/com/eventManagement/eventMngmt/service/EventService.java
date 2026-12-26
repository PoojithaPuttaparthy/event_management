package com.eventManagement.eventMngmt.service;

import com.eventManagement.eventMngmt.model.Event;
import com.eventManagement.eventMngmt.repository.EventRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EventService {

    EventRepository eventRepository;
    //constructor autowiring
    EventService(EventRepository eventRepository){
        this.eventRepository=eventRepository;
    }

    public void addEvent(Event event) {
        eventRepository.save(event);
    }

    public List<Event> getEvents() {
        return eventRepository.findAll();
    }

    public void putEvent(int id,Event event) {
        getElementById(id);
        event.setId(id);
        eventRepository.save(event);
    }

    public void deleteEvent(int id) {
        getElementById(id);
        eventRepository.deleteById(id);
    }

    public Event getElementById(int id) {
        return eventRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Event Not Found"));
    }
}
