package gestion.rh.arab.Service;

import java.util.List;
import java.util.Map;

import gestion.rh.arab.entities.Reclamation;

public interface ReclamationService {
	
	
	 Reclamation addReclamationByEmployee(Reclamation reclamation, Long employeeId);
	    Reclamation addReclamationByManager(Reclamation reclamation, Long managerId);
	    Reclamation addReclamationByRh(Reclamation reclamation, Long rhId);
	   
	    Reclamation getReclamationById(Long reclamationId);
	    
	    Reclamation updateReclamation(Reclamation reclamation);
	    void deleteReclamation(Long reclamationId);
	    
	    Reclamation assignReclamationToHR(Long reclamationId, Long rhId);
	    Reclamation assignReclamationToManager(Long reclamationId, Long managerId);


	    List<Reclamation> getReclamationsByManager(Long reclamationId , Long managerId);


	    List<Reclamation> getReclamationsByRH( Long reclamationId ,Long rhId);


	    List<Reclamation> getReclamationsByStatus(String TypeReponse);

	     List<Reclamation> getReclamationsByEmployee(Long reclamationId );

	  
	    
	    Map<String, Integer> countReclamationsByStatus();
	    
	    List<Reclamation> getAllEmployeeReclamationByManager(Long managerId);
	    
	    void reviewReclamation(Long reclamationId, Long managerId);
	    void communicateWithEmployee(Long reclamationId, Long managerId);
	    void resolveReclamationByManager(Long reclamationId, Long managerId);
	    void escalateReclamationToHR(Long reclamationId, Long managerId, Long rhId);
	    void reviewAndInterveneByHR(Long reclamationId, Long rhId);
	    void communicateWithEmployeeByHR(Long reclamationId, Long rhId);
	    void resolveReclamationByHR(Long reclamationId, Long rhId);
	    void closeReclamation(Long reclamationId);
	    public List<Reclamation> getEscalatedReclamationsForRH(Long rhId);

	    
}
