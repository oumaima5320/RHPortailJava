package gestion.rh.arab.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import gestion.rh.arab.entities.DemandeAutorisation;
import gestion.rh.arab.entities.DemandeFormation;
import gestion.rh.arab.entities.Employee;
import gestion.rh.arab.entities.Manager;
import gestion.rh.arab.entities.Rh;
import gestion.rh.arab.entities.TypeReponse;
import gestion.rh.arab.repo.DemandeAutorisationRepository;
import gestion.rh.arab.repo.EmployeeRepo;
import gestion.rh.arab.repo.ManagerRepository;
import gestion.rh.arab.repo.RHRepository;

@Service
public class DemandeAutorisationServiceImpl implements DemandeAutorisationService  {

	 @Autowired
	    EmployeeRepo employeeRepository;
	    @Autowired
	    ManagerRepository managerRepository;
	    @Autowired
	    RHRepository rhRepository;
	    @Autowired
	    DemandeAutorisationRepository demandeAuthorisationRepository;
	
	
	
	
	@Override
	public DemandeAutorisation addDemandeEmployee(DemandeAutorisation demandeAuthorisation, Long employeeId) {
		Employee employee = employeeRepository.findById(employeeId) .orElseThrow(() -> new IllegalArgumentException("Employee not found for ID: " + employeeId));
		  if (employee != null) {
		        double hoursautho = 0;
		        double minuteautho = 0;

		        hoursautho = (demandeAuthorisation.getHeurRetourAuthorisation() - demandeAuthorisation.getHeurSortieAuthorisation()) * 60;
		        minuteautho = (demandeAuthorisation.getMinuteRetourAuthorisation() - demandeAuthorisation.getMinuteSortieAuthorisation());
		        double nbtotauth = (hoursautho + minuteautho) / 60;

		        if (employee.getAuthorisationBalance() >= nbtotauth) {
		            demandeAuthorisation.setDemandeEmployee(employee);
		            demandeAuthorisation.setReponseManager(TypeReponse.ENCOURS);
		            demandeAuthorisation.setReponseRh(TypeReponse.ENCOURS);
		        } else {
		            throw new IllegalStateException("Authorisation balance < soldauthorisation");
		        }

		        return demandeAuthorisationRepository.save(demandeAuthorisation);
		    } else {
		        throw new IllegalArgumentException("Employee not found for ID: " + employeeId);
		    }
	}

	@Override
	public DemandeAutorisation addDemandeManager(DemandeAutorisation demandeAuthorisation, Long managerId) {
		 Manager manager = managerRepository.findById(managerId).orElse(null);
	        double hoursautho =0;
	        double minuteautho =0;

	        hoursautho = (demandeAuthorisation.getHeurRetourAuthorisation() - demandeAuthorisation.getHeurSortieAuthorisation()) *60;
	        minuteautho=(demandeAuthorisation.getMinuteRetourAuthorisation() - demandeAuthorisation.getMinuteSortieAuthorisation());
	        double nbtotauth=(hoursautho+minuteautho)/60;
	        if(manager.getAuthorisationBalance()>=nbtotauth){
	            demandeAuthorisation.setDemandeManager(manager);
	            demandeAuthorisation.setReponseRh(TypeReponse.ENCOURS);
	        }
	        else {
	            throw new IllegalStateException("Authorisation balance < soldauthorisation");

	        }

	        return demandeAuthorisationRepository.save(demandeAuthorisation);
	}

	@Override
	public DemandeAutorisation addDemandeRh(DemandeAutorisation demandeAuthorisation, Long rhId) {
		 Rh rh = rhRepository.findById(rhId).orElse(null);
	        demandeAuthorisation.setDemandeRh(rh);
	        return demandeAuthorisationRepository.save(demandeAuthorisation);
	}

	@Override
	public ResponseEntity<DemandeAutorisation> acceptByManager(Long id, Long managerId) {
		 DemandeAutorisation existingDemandeAuthorisation = getDemandeById(id);
	        if (existingDemandeAuthorisation.getReponseManager() == TypeReponse.ENCOURS && existingDemandeAuthorisation.getReponseRh()==TypeReponse.ENCOURS) {
	            if (existingDemandeAuthorisation.getDemandeEmployee().getResponsableEmployee().getId() == managerId){
	            existingDemandeAuthorisation.setReponseManager(TypeReponse.ACCEPTER_BY_MANAGER);
	            demandeAuthorisationRepository.save(existingDemandeAuthorisation);
	            }else{
	                throw new IllegalStateException("THIS IS NOT THE MANAGER OF THIS EMPLOYEE");
	            }
	        } else {
	            throw new IllegalStateException("Demande Conge is not pending for approval");
	        }
	        return ResponseEntity.ok(existingDemandeAuthorisation);
		
	}

	@Override
	public ResponseEntity<DemandeAutorisation> refuseByManager(Long id, Long managerId) {
		 DemandeAutorisation existingDemandeAuthorisation = getDemandeById(id);
	        if (existingDemandeAuthorisation.getReponseManager() == TypeReponse.ENCOURS && existingDemandeAuthorisation.getReponseRh()==TypeReponse.ENCOURS) {
	            if (existingDemandeAuthorisation.getDemandeEmployee().getResponsableEmployee().getId() == managerId){
	            existingDemandeAuthorisation.setReponseManager(TypeReponse.REFUSER_BY_MANAGER);
	            demandeAuthorisationRepository.save(existingDemandeAuthorisation);
	            }
	            else{
	                throw new IllegalStateException("THIS IS NOT THE MANAGER OF THIS EMPLOYEE");
	            }
	        } else {
	            throw new IllegalStateException("Demande Conge is not pending for approval");
	        }
	        return ResponseEntity.ok(existingDemandeAuthorisation);
	}

	@Override
	public ResponseEntity<DemandeAutorisation> acceptByRH(Long id) {
		 DemandeAutorisation existingDemandeAuthorisation = getDemandeById(id);
	        double hoursautho =0;
	        double minuteautho =0;

	        hoursautho = (existingDemandeAuthorisation.getHeurRetourAuthorisation() - existingDemandeAuthorisation.getHeurSortieAuthorisation()) *60;
	        minuteautho=(existingDemandeAuthorisation.getMinuteRetourAuthorisation() - existingDemandeAuthorisation.getMinuteSortieAuthorisation());
	        double nbtotauth=(hoursautho+minuteautho)/60;
	        System.out.println(nbtotauth);
	        if (existingDemandeAuthorisation.getReponseManager() == TypeReponse.ACCEPTER_BY_MANAGER && existingDemandeAuthorisation.getReponseRh()==TypeReponse.ENCOURS|| existingDemandeAuthorisation.getReponseManager()==null  && existingDemandeAuthorisation.getReponseRh()==TypeReponse.ENCOURS) {
	            existingDemandeAuthorisation.setReponseRh(TypeReponse.ACCEPTER_BY_RH);
	            if(existingDemandeAuthorisation.getDemandeEmployee()!=null){
	                double soldauthor = existingDemandeAuthorisation.getDemandeEmployee().getAuthorisationBalance() - nbtotauth;
	                existingDemandeAuthorisation.getDemandeEmployee().setAuthorisationBalance(soldauthor);
	                Employee employee = employeeRepository.findById(existingDemandeAuthorisation.getDemandeEmployee().getId()).orElse(null);
	                employee.setAuthorisationBalance(soldauthor);
	            }
	            if(existingDemandeAuthorisation.getDemandeManager() !=null){
	                double managersold = existingDemandeAuthorisation.getDemandeManager().getAuthorisationBalance() - nbtotauth;
	                existingDemandeAuthorisation.getDemandeManager().setAuthorisationBalance(managersold);
	                Manager manager = managerRepository.findById(existingDemandeAuthorisation.getDemandeManager().getId()).orElse(null);
	                manager.setAuthorisationBalance(managersold);
	            }
	            demandeAuthorisationRepository.save(existingDemandeAuthorisation);
	        } else {
	            throw new IllegalStateException("Demande Authorisaiton is not approved by manager yet");
	        }
	        return ResponseEntity.ok(existingDemandeAuthorisation);
		
	}

	@Override
	public ResponseEntity<DemandeAutorisation> refuseByRH(Long id) {
		 DemandeAutorisation existingDemandeAuthorisation = getDemandeById(id);
	        if (existingDemandeAuthorisation.getReponseManager() == TypeReponse.ACCEPTER_BY_MANAGER && existingDemandeAuthorisation.getReponseRh()==TypeReponse.ENCOURS || existingDemandeAuthorisation.getReponseManager()==null && existingDemandeAuthorisation.getReponseRh()==TypeReponse.ENCOURS ) {
	            existingDemandeAuthorisation.setReponseRh(TypeReponse.REFUSER_BY_RH);
	            demandeAuthorisationRepository.save(existingDemandeAuthorisation);
	        } else {
	            throw new IllegalStateException("Demande Authorisation is not approved by manager yet");
	        }
	        return ResponseEntity.ok(existingDemandeAuthorisation);
		
	}

	@Override
	public void deleteDemandeById(Long id) {
		demandeAuthorisationRepository.deleteById(id);
		
	}

	@Override
	public DemandeAutorisation getDemandeById(Long id) {
		Optional<DemandeAutorisation> demandeAuthorisation = demandeAuthorisationRepository.findById(id);
        return demandeAuthorisation.isPresent()?demandeAuthorisation.get():null;
	}

	@Override
	public List<DemandeAutorisation> getAllDemandesAuthorisation() {
		return demandeAuthorisationRepository.findAll();
	}

	@Override
	public List<DemandeAutorisation> getEmployeesDemandeAuthorisationByManagerId(Long managerId) {
		 return demandeAuthorisationRepository.findByDemandeEmployeeResponsableEmployeeId(managerId);
	}

	@Override
	public List<DemandeAutorisation> getEmployeesDemandeAuthorisationById(Long employeeId) {
		 return demandeAuthorisationRepository.findByDemandeEmployeeId(employeeId);
	}

	@Override
	public List<DemandeAutorisation> getManagersDemandeAuthorisationById(Long managerId) {
		 return demandeAuthorisationRepository.findByDemandeManagerId(managerId);
	}

	@Override
	public List<DemandeAutorisation> getRhsDemandeAuthorisationById(Long rhId) {
		return demandeAuthorisationRepository.findByDemandeRhId(rhId);
	}

	@Override
	public List<DemandeAutorisation> getAllDemandeAuthoWithEmployee() {
		 return demandeAuthorisationRepository.findAllDemandeCongeeWithEmployee();
	}

	@Override
	public List<DemandeAutorisation> getAllDemandeAuthoWithManager() {
		return demandeAuthorisationRepository.findAllDemandeCongeeWithManager();
	}

	@Override
	public List<DemandeAutorisation> getAllDemandeAuthoWithRh() {
		return demandeAuthorisationRepository.findAllDemandeCongeeWithRh();
	}

}
