package gestion.rh.arab.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestion.rh.arab.entities.Departement;
import gestion.rh.arab.entities.Manager;


@Repository
public interface DepartementRepo extends JpaRepository<Departement, Integer> {
	Optional<Departement> findById(Long id);
	
	Optional<Departement> findByName(String name);
	
	List<Departement> findByResponsableService(Manager responsableService);

}
