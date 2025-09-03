package gestion.rh.arab.Service;

import java.util.HashMap;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import gestion.rh.arab.entities.Employee;
import gestion.rh.arab.entities.Manager;
import gestion.rh.arab.entities.Reclamation;
import gestion.rh.arab.entities.ReclamationStatus;
import gestion.rh.arab.entities.Rh;
import gestion.rh.arab.entities.TypeReponse;
import gestion.rh.arab.repo.EmployeeRepo;
import gestion.rh.arab.repo.ManagerRepository;
import gestion.rh.arab.repo.RHRepository;
import gestion.rh.arab.repo.ReclamationRepository;
import gestion.rh.arab.repo.UserRepo;

@Service
public class ReclamationServiceImpl implements ReclamationService{

	@Autowired
	private ManagerRepository managerRepository;
	@Autowired
	private UserRepo userRepository;
	@Autowired
	private EmployeeRepo employeeRepository;
	
	@Autowired
	private ReclamationRepository reclamationRepository;
	
	@Autowired
	private RHRepository rhRepository;
	
	@Override
	public Reclamation addReclamationByEmployee(Reclamation reclamation, Long employeeId) {
		
		Optional<Employee> employee = employeeRepository.findById(employeeId);

	    if (employee != null) {
	        reclamation.setEmployee(employee);
	        reclamation.setType("Complaint");
	        reclamation.setDescription("I have a complaint regarding the working conditions.");
	        reclamation.setTypeReponse(TypeReponse.ENCOURS);
	        return reclamationRepository.save(reclamation);
	    } else {
	        throw new IllegalArgumentException("Invalid employee ID");
	    }
	}



	@Override
	public Reclamation addReclamationByManager(Reclamation reclamation, Long managerId) {
		 Manager manager = managerRepository.findById(managerId)
		            .orElse(null);

		    if (manager == null) {
		        throw new IllegalArgumentException("Invalid manager ID");
		    }

		    reclamation.setManager(manager);
		    reclamation.setType("Complaint");
		    reclamation.setDescription("I have a complaint regarding the working conditions."); // Set the description field
		    reclamation.setTypeReponse(TypeReponse.ENCOURS);

		    return reclamationRepository.save(reclamation);
	}

	@Override
	public Reclamation addReclamationByRh(Reclamation reclamation, Long rhId) {
		Rh rh = rhRepository.findById(rhId)
	            .orElse(null);

	    if (rh == null) {
	        throw new IllegalArgumentException("Invalid RH ID");
	    }

	    reclamation.setRh(rh);
	    reclamation.setType("Complaint");
	    reclamation.setDescription("I have a complaint regarding the working conditions."); // Set the description field
	    reclamation.setTypeReponse(TypeReponse.ENCOURS);


	    return reclamationRepository.save(reclamation);
	}



	@Override
	public Reclamation getReclamationById(Long reclamationId) {
		 return reclamationRepository.findById(reclamationId)
		            .orElseThrow(() -> new IllegalArgumentException("Invalid reclamation ID"));
		}
	



	@Override
	public Reclamation updateReclamation(Reclamation reclamation) {
		 return reclamationRepository.save(reclamation);
	}



	@Override
	public void deleteReclamation(Long reclamationId) {
		reclamationRepository.deleteById(reclamationId);
		
	}



	@Override
	public Reclamation assignReclamationToHR(Long reclamationId, Long rhId) {
		 Reclamation reclamation = getReclamationById(reclamationId);
		    Rh rh = rhRepository.findById(rhId)
		            .orElseThrow(() -> new IllegalArgumentException("Invalid RH ID"));

		    reclamation.setRh(rh);
		    return reclamationRepository.save(reclamation);
	}



	@Override
	public Reclamation assignReclamationToManager(Long reclamationId, Long managerId) {
		 Reclamation reclamation = getReclamationById(reclamationId);
		    Manager manager = managerRepository.findById(managerId)
		            .orElseThrow(() -> new IllegalArgumentException("Invalid manager ID"));

		    reclamation.setManager(manager);
		    return reclamationRepository.save(reclamation);
	}
	 @Override
	    public List<Reclamation> getAllEmployeeReclamationByManager(Long managerId) {
	        // You can fetch reclamations based on the manager ID using the repository method
	        return reclamationRepository.findByManagerId(managerId);
	    }



	@Override
	public List<Reclamation> getReclamationsByManager(Long reclamationId ,Long managerId) {
		 return reclamationRepository.findByManagerId(managerId);
	}



	@Override
	public List<Reclamation> getReclamationsByRH(Long reclamationId,Long rhId) {
		return reclamationRepository.findByRhId(rhId);

	}



	@Override
	public List<Reclamation> getReclamationsByStatus(String TypeReponse) {
		 return reclamationRepository.findByTypeReponse(TypeReponse.valueOf(TypeReponse));
	}



	


	




	  @Override
	    public Map<String, Integer> countReclamationsByStatus() {
	        Map<String, Integer> countByStatus = new HashMap<>();

	        // Assuming you have a method in the reclamationRepository to count by TypeReponse
	        int enCoursCount = reclamationRepository.countReclamationsByTypeReponse(TypeReponse.ENCOURS);
	        int traiteCount = reclamationRepository.countReclamationsByTypeReponse(TypeReponse.TRAITE);
	        int nonTraiteCount = reclamationRepository.countReclamationsByTypeReponse(TypeReponse.NON_TRAITE);

	        countByStatus.put("ENCOURS", enCoursCount);
	        countByStatus.put("TRAITE", traiteCount);
	        countByStatus.put("NON_TRAITE", nonTraiteCount);

	        return countByStatus;
	    }
	



	@Override
	public void reviewReclamation(Long reclamationId, Long managerId) {
		 Reclamation reclamation = reclamationRepository.findById(reclamationId).orElse(null);

		    if (reclamation != null) {
		        if (reclamation.getTypeReponse() == TypeReponse.ENCOURS) {
		            if (reclamation.getEmployee().getResponsableEmployee().getId().equals(managerId)) {
		                // Perform actions for reviewing the reclamation by the manager
		                reclamation.setTypeReponse(TypeReponse.ACCEPTER_BY_MANAGER);
		                reclamationRepository.save(reclamation);
		            } else {
		                throw new IllegalStateException("This is not the manager of the employee");
		            }
		        } else {
		            throw new IllegalStateException("Reclamation is not pending for review");
		        }
		    } else {
		        throw new IllegalArgumentException("Invalid reclamation ID");
		    }
	}

	public class InvalidReclamationException extends RuntimeException {
	    public InvalidReclamationException(String message) {
	        super(message);
	    }
	}

	@Override
	public void communicateWithEmployee(Long reclamationId, Long managerId) {
		 Reclamation reclamation = reclamationRepository.findById(reclamationId).orElse(null);

		    if (reclamation == null) {
		        // Handle the case when the reclamation is not found
		        // You can throw an exception, log an error, or perform any necessary actions
		    	throw new InvalidReclamationException("Invalid reclamation ID");
		    }

		    // Retrieve the necessary information for communication
		    Employee employee = reclamation.getEmployee();
		    String message = "Your reclamation with ID " + reclamationId + " is under review by your manager.";

		    // Perform the communication with the employee
		    // This can be done through direct messaging, in-person meetings, or other means of communication
		    // For example, you can make use of chat functionalities or schedule a meeting with the employee

		    // Here's an example of printing the message to the console
		    System.out.println("Communication with Employee:");
		    System.out.println("Employee ID: " + employee.getId());
		    System.out.println("Message: " + message);
		
	}



	@Override
	public void resolveReclamationByManager(Long reclamationId, Long managerId) {
		 Reclamation reclamation = reclamationRepository.findById(reclamationId)
				  .orElseThrow(() -> new IllegalArgumentException("Invalid reclamation ID"));

		    // Check if the manager is the assigned manager for the reclamation
		    if (!managerId.equals(reclamation.getManager().getId())) {
		        throw new IllegalStateException("You are not authorized to resolve this reclamation");
		    }

		    // Update the reclamation status and resolution description
		    reclamation.setStatus(ReclamationStatus.RESOLU);
		    reclamation.setDescription("Reclamation resolved by manager");

		    reclamationRepository.save(reclamation);
	}



	@Override
	public void escalateReclamationToHR(Long reclamationId, Long managerId, Long rhId) {
		 Reclamation reclamation = reclamationRepository.findById(reclamationId)
		            .orElseThrow(() -> new IllegalArgumentException("Invalid reclamation ID"));

		    // Check if the manager is the assigned manager for the reclamation
		    if (!managerId.equals(reclamation.getManager().getId())) {
		        throw new IllegalStateException("You are not authorized to escalate this reclamation");
		    }

		    // Assign the reclamation to the HR personnel
		    Rh rh = rhRepository.findById(rhId)
		            .orElseThrow(() -> new IllegalArgumentException("Invalid HR ID"));
		    reclamation.setRh(rh);

		    // Update the reclamation status
		    reclamation.setStatus(ReclamationStatus.ESCALATEDTORH);

		    reclamationRepository.save(reclamation);
		
	}



	@Override
	public void reviewAndInterveneByHR(Long reclamationId, Long rhId) {
		  Reclamation reclamation = reclamationRepository.findById(reclamationId)
				  .orElseThrow(() -> new IllegalArgumentException("Invalid reclamation ID"));


		    // Check if the RH is assigned to the reclamation
		    if (!rhId.equals(reclamation.getRh().getId())) {
		    	throw new IllegalStateException("You are not authorized to review and intervene in this reclamation");
		    }

		    // Perform the necessary review and intervention actions
		    // This can include assessing the reclamation, gathering additional information, collaborating with relevant stakeholders, etc.

		    // Save the updated reclamation entity in the repository
		    reclamationRepository.save(reclamation);
		
	}



	@Override
	public void communicateWithEmployeeByHR(Long reclamationId, Long rhId) {
		 Reclamation reclamation = reclamationRepository.findById(reclamationId)
				 .orElseThrow(() -> new IllegalArgumentException("Invalid reclamation ID"));
		    // Check if the RH is assigned to the reclamation
		    if (!rhId.equals(reclamation.getRh().getId())) {
		    	 throw new IllegalStateException("You are not authorized to communicate with the employee regarding this reclamation");
		    }

		
	}



	@Override
	public void resolveReclamationByHR(Long reclamationId, Long rhId) {
		Reclamation reclamation = reclamationRepository.findById(reclamationId)
				 .orElseThrow(() -> new IllegalArgumentException("Invalid reclamation ID"));
	    // Check if the RH is assigned to the reclamation
	    if (!rhId.equals(reclamation.getRh().getId())) {
	    	throw new IllegalStateException("You are not authorized to resolve this reclamation");
	    }

	    // Perform the necessary actions to resolve the reclamation
	    // This can include assessing the concerns, taking appropriate actions, communicating the resolution to the employee, etc.

	    // Update the reclamation status and resolution description
	    reclamation.setStatus(ReclamationStatus.RESOLU);
	    reclamation.setDescription("Reclamation resolved by HR");

	    // Save the updated reclamation entity in the repository
	    reclamationRepository.save(reclamation);
		
	}



	@Override
	public void closeReclamation(Long reclamationId) {
		Reclamation reclamation = reclamationRepository.findById(reclamationId)
	            .orElseThrow(() -> new IllegalArgumentException("Invalid reclamation ID"));

	    // Perform any necessary actions to close the reclamation
	    // This can include verifying that all required steps have been taken, updating the status, providing a summary, etc.

	    // Update the reclamation status to indicate closure
	    reclamation.setStatus(ReclamationStatus.CLOSED);

	    // Save the updated reclamation entity in the repository
	    reclamationRepository.save(reclamation);
		
	}



	@Override
	public List<Reclamation> getReclamationsByEmployee( Long employeeId) {
		// TODO Auto-generated method stub
		 return reclamationRepository.findByEmployeeId(employeeId);
	}



	@Override
	public List<Reclamation> getEscalatedReclamationsForRH(Long rhId) {
		return reclamationRepository.findByRhIdAndStatus(rhId, ReclamationStatus.ESCALATEDTORH);
	}



	
	
	
	

}
