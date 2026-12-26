package com.eventManagement.eventMngmt.controller;

import com.eventManagement.eventMngmt.model.Event;
import com.eventManagement.eventMngmt.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EventController {

    EventService eventService;
    //constructor autowiring
    EventController(EventService eventService){
        this.eventService=eventService;
    }


    @PostMapping("/events")
    public void addEvent(@RequestBody Event event){
        eventService.addEvent(event);
    }

    @GetMapping("/events")
    public ResponseEntity<List<Event>> getEvents(){
        return new ResponseEntity<>(eventService.getEvents(), HttpStatus.OK);
    }

    @GetMapping("/events/{id}")
    public Event getEventById(@PathVariable int id){
        return eventService.getElementById(id);
    }

    @PutMapping("/events/{id}")
    public void putEvent(@PathVariable int id,@RequestBody Event event){
        eventService.putEvent(id,event);
    }

    @DeleteMapping("/events/{id}")
    public void deleteEvent(@PathVariable int id){
        eventService.deleteEvent(id);
    }
}
