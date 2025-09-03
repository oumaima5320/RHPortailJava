package gestion.rh.arab.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import gestion.rh.arab.entities.DemandeAutorisation;

@Repository
public interface DemandeAutorisationRepository extends JpaRepository<DemandeAutorisation, Long>{
	
	 List<DemandeAutorisation> findByDemandeEmployeeResponsableEmployeeId(Long managerId);

	    List<DemandeAutorisation> findByDemandeEmployeeId(Long employeeId);

	    List<DemandeAutorisation> findByDemandeManagerId(Long managerId);

	    List<DemandeAutorisation> findByDemandeRhId(Long rhId);

	    @Query("SELECT d FROM DemandeAutorisation d JOIN FETCH d.demandeEmployee")
	    List<DemandeAutorisation> findAllDemandeCongeeWithEmployee();

	    @Query("SELECT d FROM DemandeAutorisation d JOIN FETCH d.demandeManager")
	    List<DemandeAutorisation> findAllDemandeCongeeWithManager();

	    @Query("SELECT d FROM DemandeAutorisation d JOIN FETCH d.demandeRh")
	    List<DemandeAutorisation> findAllDemandeCongeeWithRh();
	

}
