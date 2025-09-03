package gestion.rh.arab.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import gestion.rh.arab.entities.DemandeCongee;

@Repository
public interface DemandeCongeeRepo extends JpaRepository<DemandeCongee,Long >{
	 
	
	 List<DemandeCongee> findByDemandeEmployeeResponsableEmployeeId(Long managerId);
	    List<DemandeCongee> findByDemandeEmployeeId(Long employeeId);

	    List<DemandeCongee> findByDemandeManagerId(Long managerId);

	    List<DemandeCongee> findByDemandeRhId(Long rhId);

	    @Query("SELECT d FROM DemandeCongee d JOIN FETCH d.demandeEmployee")
	    List<DemandeCongee> findAllDemandeCongeeWithEmployee();

	    @Query("SELECT d FROM DemandeCongee d JOIN FETCH d.demandeManager")
	    List<DemandeCongee> findAllDemandeCongeeWithManager();

	    @Query("SELECT d FROM DemandeCongee d JOIN FETCH d.demandeRh")
	    List<DemandeCongee> findAllDemandeCongeeWithRh();



}

