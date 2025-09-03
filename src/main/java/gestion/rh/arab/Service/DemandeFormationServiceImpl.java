package gestion.rh.arab.Service;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import gestion.rh.arab.entities.DemandeFormation;
import gestion.rh.arab.entities.Employee;
import gestion.rh.arab.entities.Manager;
import gestion.rh.arab.entities.Rh;
import gestion.rh.arab.entities.TypeReponse;
import gestion.rh.arab.repo.DemandeFormationRepository;
import gestion.rh.arab.repo.EmployeeRepo;
import gestion.rh.arab.repo.ManagerRepository;
import gestion.rh.arab.repo.RHRepository;

@Service
public class DemandeFormationServiceImpl implements DemandeFormationService{

	 @Autowired
	    EmployeeRepo employeeRepository;
	    @Autowired
	    ManagerRepository managerRepository;
	    @Autowired
	    RHRepository rhRepository;
	    @Autowired
	    DemandeFormationRepository demandeFormationRepository;
	
	
	
	
	
	
	
	
	@Override
	public DemandeFormation addDemandeEmployee(DemandeFormation demandeFormation, Long employeeId) {
		Employee employee = employeeRepository.findById(employeeId).orElse(null);
        demandeFormation.setDemandeEmployee(employee);
        demandeFormation.setReponseManager(TypeReponse.ENCOURS);
        return demandeFormationRepository.save(demandeFormation);
	}

	@Override
	
	public DemandeFormation addDemandeManager(DemandeFormation demandeFormation, Long managerId) {
	    Manager manager = managerRepository.findById(managerId).orElse(null);
	    demandeFormation.setDemandeManager(manager);
	    return demandeFormationRepository.save(demandeFormation);
	}


	@Override
	public DemandeFormation addDemandeRh(DemandeFormation demandeFormation, Long rhId) {
		 Rh rh = rhRepository.findById(rhId).orElse(null);
	        demandeFormation.setDemandeRh(rh);
	        return demandeFormationRepository.save(demandeFormation);
	}

	@Override
	public ResponseEntity<DemandeFormation> acceptByManager(Long id, Long managerId) {
		 DemandeFormation existingDemandeFormation = getDemandeById(id);
		 System.out.println(existingDemandeFormation);
	        if (existingDemandeFormation.getReponseManager() == TypeReponse.ENCOURS ) {
	            if (existingDemandeFormation.getDemandeEmployee().getResponsableEmployee().getId() == managerId){
	            existingDemandeFormation.setReponseManager(TypeReponse.ACCEPTER_BY_MANAGER);
	            demandeFormationRepository.save(existingDemandeFormation);
	            }else{
	                throw new IllegalStateException("THIS IS NOT THE MANAGER OF THIS EMPLOYEE");
	            }
	        } else {
	            throw new IllegalStateException("Demande Conge is not pending for approval");
	        }
	        
	        return ResponseEntity.ok(existingDemandeFormation);
		
	}

	@Override
	public ResponseEntity<DemandeFormation> refuseByManager(Long id, Long managerId) {
		 DemandeFormation existingDemandeFormation = getDemandeById(id);
	        if (existingDemandeFormation.getReponseManager() == TypeReponse.ENCOURS) {
	            if (existingDemandeFormation.getDemandeEmployee().getResponsableEmployee().getId() == managerId){
	            existingDemandeFormation.setReponseManager(TypeReponse.REFUSER_BY_MANAGER);
	            demandeFormationRepository.save(existingDemandeFormation);
	            }
	            else{
	                throw new IllegalStateException("THIS IS NOT THE MANAGER OF THIS EMPLOYEE");
	            }
	        } else {
	            throw new IllegalStateException("Demande Conge is not pending for approval");
	        }
			return ResponseEntity.ok(existingDemandeFormation);
		
	}

	@Override
	public void deleteDemandeById(Long id) {
		 demandeFormationRepository.deleteById(id);
		
	}

	@Override
	public DemandeFormation getDemandeById(Long id) {
		Optional<DemandeFormation> demandeFormation = demandeFormationRepository.findById(id);
        return demandeFormation.isPresent()?demandeFormation.get():null;
	}

	@Override
	public List<DemandeFormation> getAllDemandesFormation() {
		  return demandeFormationRepository.findAll();
	}

	@Override
	public List<DemandeFormation> getEmployeesDemandeFormationByManagerId(Long managerId) {
		 return demandeFormationRepository.findByDemandeEmployeeResponsableEmployeeId(managerId);
	}

	@Override
	public List<DemandeFormation> getEmployeesDemandeFormationById(Long employeeId) {
		 return demandeFormationRepository.findByDemandeEmployeeId(employeeId);
	}

	@Override
	public List<DemandeFormation> getManagersDemandeFormationById(Long managerId) {
		 return demandeFormationRepository.findByDemandeManagerId(managerId);
	}

	@Override
	public List<DemandeFormation> getRhsDemandeFormationById(Long rhId) {
		 return demandeFormationRepository.findByDemandeRhId(rhId);
	}

	@Override
	public List<DemandeFormation> getAllDemandeFormWithEmployee() {
		return demandeFormationRepository.findAllDemandeFormWithEmployee();
	}

	@Override
	public List<DemandeFormation> getAllDemandeFormWithManager() {
		 return demandeFormationRepository.findAllDemandeFormWithManager();
	}

	@Override
	public List<DemandeFormation> getAllDemandeFormWithRh() {
		 return demandeFormationRepository.findAllDemandeFormWithRh();
	}

}
