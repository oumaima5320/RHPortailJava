package gestion.rh.arab.Service;

import java.util.List;

import gestion.rh.arab.entities.Departement;

public interface DepartementService {
	
	
	public List<Departement> getAllServices();

	Departement addServices(Departement services);

	void deleteServicesById(Long id);

	Departement getServicesById(Long id);

	Departement updateService(Departement updatedService);

}
