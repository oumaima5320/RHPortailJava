package gestion.rh.arab.Controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gestion.rh.arab.Service.EventService;
import gestion.rh.arab.entities.Evenement;


@RestController
@RequestMapping("/api/events")
@CrossOrigin("*")
public class EventController {
	 @Autowired
	    private EventService eventService;
	 
	 
	 @PostMapping("")
	    public Evenement addEvent(@RequestBody Evenement evenement) {
	        return eventService.addEvent(evenement);
	    }

	    @PutMapping("/{id}")
	    public Evenement updateEvent( @RequestBody Evenement evenement) {
	        return eventService.updateEvent(evenement);
	    }

	    @DeleteMapping("/{id}")
	    public void deleteEvent(@PathVariable Long id) {
	        eventService.deleteEventById(id);
	    }

	    @GetMapping("")
	    public List<Evenement> getAllEvents() {
	        return eventService.getAllEvents();
	    }

	    @GetMapping("/{id}")
	    public Evenement getEventById(@PathVariable Long id) {
	        return eventService.getEventById(id);
	    }
}
