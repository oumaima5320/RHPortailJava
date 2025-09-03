package gestion.rh.arab.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import gestion.rh.arab.entities.Reclamation;
import gestion.rh.arab.entities.ReclamationStatus;
import gestion.rh.arab.entities.TypeReponse;

@Repository
public interface ReclamationRepository extends JpaRepository<Reclamation, Long> {

	List<Reclamation> findByManagerId(Long managerId);

	List<Reclamation> findByRhId(Long rhId);

	List<Reclamation> findByTypeReponse(String valueOf);
	
	@Query("SELECT r.typeReponse, COUNT(r) FROM Reclamation r GROUP BY r.typeReponse")
    List<Object[]> countReclamationsByStatus();

	int countReclamationsByTypeReponse(TypeReponse encours);
	List<Reclamation> findByEmployeeId(Long employeeId);
	List<Reclamation> findByRhIdAndStatus(Long rhId, ReclamationStatus status);
}

