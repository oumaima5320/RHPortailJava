package gestion.rh.arab.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import gestion.rh.arab.entities.DemandeFormation;

@Repository

public interface DemandeFormationRepository extends JpaRepository<DemandeFormation, Long> {
	 List<DemandeFormation> findByDemandeEmployeeResponsableEmployeeId(Long managerId);
	    List<DemandeFormation> findByDemandeEmployeeId(Long employeeId);

	    List<DemandeFormation> findByDemandeManagerId(Long managerId);

	   List<DemandeFormation> findByDemandeRhId(Long rhId);

	    @Query("SELECT d FROM DemandeFormation d JOIN FETCH d.demandeEmployee")
	  List<DemandeFormation> findAllDemandeFormWithEmployee();

	    @Query("SELECT d FROM DemandeFormation d JOIN FETCH d.demandeManager")
	    List<DemandeFormation> findAllDemandeFormWithManager();

	    @Query("SELECT d FROM DemandeFormation d JOIN FETCH d.demandeRh")
	    List<DemandeFormation> findAllDemandeFormWithRh();

}
