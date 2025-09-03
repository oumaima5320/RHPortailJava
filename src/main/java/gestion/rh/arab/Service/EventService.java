package gestion.rh.arab.Service;

import java.util.List;

import gestion.rh.arab.entities.Evenement;



public interface EventService {

	Evenement addEvent(Evenement evenement);
    Evenement updateEvent(Evenement evenement);
    void deleteEventById(Long id);
    List<Evenement> getAllEvents();
    Evenement getEventById(Long id);

}
