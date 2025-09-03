package gestion.rh.arab.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gestion.rh.arab.entities.Evenement;
import gestion.rh.arab.repo.EventRepository;




@Service
public class EventServiceImpl implements EventService {
	 @Autowired
	    private EventRepository eventRepository;

	@Override
	public Evenement addEvent(Evenement evenement) {
		return eventRepository.save(evenement);
	}

	@Override
	public Evenement updateEvent(Evenement evenement) {
		 return eventRepository.save(evenement);
	}

	@Override
	public void deleteEventById(Long id) {
		  eventRepository.deleteById(id);

		
	}

	@Override
	public List<Evenement> getAllEvents() {
		 return eventRepository.findAll();
	}

	@Override
	public Evenement getEventById(Long id) {
		Optional<Evenement> event = eventRepository.findById(id);
        return event.isPresent()?event.get():null;
    }
	}
	


