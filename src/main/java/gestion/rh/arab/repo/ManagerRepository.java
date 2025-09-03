package gestion.rh.arab.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import gestion.rh.arab.entities.Manager;

@Repository
public interface ManagerRepository extends JpaRepository<Manager, Long>{
	Optional<Manager> findById(Long id);
	
	@Query("select m.id, m.firstname, m.numeroTelephone, m.lastname, m.password, m.email, m.congeDuration, m.congeeBalance, m.matricule, "
			+ "m.salaire,\r\n"
			+ "m.adresse, m.dateEmbauche, m.datenaissance, m.authorisationBalance, m.role from Manager m")
	List<Object> getAllManagers();
	
}
