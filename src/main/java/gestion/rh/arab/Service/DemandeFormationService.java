package gestion.rh.arab.Service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import gestion.rh.arab.entities.DemandeFormation;

public interface DemandeFormationService {
	
	 DemandeFormation addDemandeEmployee(DemandeFormation demandeFormation, Long employeeId);

	    DemandeFormation addDemandeManager(DemandeFormation demandeFormation, Long managerId);

	    DemandeFormation addDemandeRh(DemandeFormation demandeFormation, Long rhId);

	    ResponseEntity<DemandeFormation> acceptByManager(Long id, Long managerId);

	    ResponseEntity<DemandeFormation> refuseByManager(Long id, Long managerId);

	    void deleteDemandeById(Long id);

	    DemandeFormation getDemandeById(Long id);

	    List<DemandeFormation> getAllDemandesFormation();

	    List<DemandeFormation> getEmployeesDemandeFormationByManagerId(Long managerId);

	    List<DemandeFormation> getEmployeesDemandeFormationById(Long employeeId);

	    List<DemandeFormation> getManagersDemandeFormationById(Long managerId);

	    List<DemandeFormation> getRhsDemandeFormationById(Long rhId);

	    List<DemandeFormation> getAllDemandeFormWithEmployee();
	    List<DemandeFormation> getAllDemandeFormWithManager();
	    List<DemandeFormation> getAllDemandeFormWithRh();


}
