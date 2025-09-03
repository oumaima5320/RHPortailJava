package gestion.rh.arab.Service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import gestion.rh.arab.entities.Demande;
import gestion.rh.arab.entities.DemandeCongee;

public interface DemandeCongeeService {
	//
	 DemandeCongee addDemandeEmployee(DemandeCongee demandeCongee, Long employeeId);

	    DemandeCongee addDemandeManager(DemandeCongee demandeCongee, Long managerId);

	    DemandeCongee addDemandeRh(DemandeCongee demandeCongee, Long rhId);
//
	    ResponseEntity<DemandeCongee> acceptByManager(Long id, Long managerId);

	    ResponseEntity<DemandeCongee>  refuseByManager(Long id, Long managerId);

	    ResponseEntity<DemandeCongee> acceptByRH(Long id);

	    ResponseEntity<DemandeCongee>  refuseByRH(Long id);

	    void deleteDemandeById(Long id);

	    DemandeCongee getDemandeById(Long id);

	    List<DemandeCongee> getAllDemandesCongee();

	    List<DemandeCongee> getEmployeesDemandesCongeeByManagerId(Long managerId);

	    List<DemandeCongee> getEmployeesDemandesCongeeById(Long employeeId);

	    List<DemandeCongee> getManagersDemandesCongeeById(Long managerId);

	    List<DemandeCongee> getRhsDemandesCongeeById(Long rhId);
	    List<DemandeCongee> getAllDemandeCongeeWithEmployee();
	    List<DemandeCongee> getAllDemandeCongeeWithManager();
	    List<DemandeCongee> getAllDemandeCongeeWithRh();


	    List<Demande> getPendingCongeeDemandsByManager(Long managerId);

	    List<Demande> getApprovedCongeeDemandsByManager(Long managerId);

	    List<Demande> getRefusedCongeeDemandsByManager(Long managerId);
}
