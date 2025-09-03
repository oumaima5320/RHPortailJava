package gestion.rh.arab.Service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import gestion.rh.arab.entities.DemandeAutorisation;
import gestion.rh.arab.entities.DemandeFormation;

public interface DemandeAutorisationService {
	
	  DemandeAutorisation addDemandeEmployee(DemandeAutorisation demandeAuthorisation, Long employeeId);

	    DemandeAutorisation addDemandeManager(DemandeAutorisation demandeAuthorisation, Long managerId);

	    DemandeAutorisation addDemandeRh(DemandeAutorisation demandeAuthorisation, Long rhId);
	    
	    
	    
	    
	    ResponseEntity<DemandeAutorisation> acceptByManager(Long id, Long managerId);

	    ResponseEntity<DemandeAutorisation> refuseByManager(Long id, Long managerId);

	    ResponseEntity<DemandeAutorisation> acceptByRH(Long id);

	    ResponseEntity<DemandeAutorisation> refuseByRH(Long id);

	    void deleteDemandeById(Long id);

	    DemandeAutorisation getDemandeById(Long id);

	    List<DemandeAutorisation> getAllDemandesAuthorisation();

	    List<DemandeAutorisation> getEmployeesDemandeAuthorisationByManagerId(Long managerId);

	    List<DemandeAutorisation> getEmployeesDemandeAuthorisationById(Long employeeId);

	    List<DemandeAutorisation> getManagersDemandeAuthorisationById(Long managerId);

	    List<DemandeAutorisation> getRhsDemandeAuthorisationById(Long rhId);

	    List<DemandeAutorisation> getAllDemandeAuthoWithEmployee();
	    List<DemandeAutorisation> getAllDemandeAuthoWithManager();
	    List<DemandeAutorisation> getAllDemandeAuthoWithRh();



}
