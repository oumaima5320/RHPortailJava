package gestion.rh.arab.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import gestion.rh.arab.entities.Demande;
import gestion.rh.arab.entities.DemandeCongee;
import gestion.rh.arab.entities.Departement;
import gestion.rh.arab.entities.Employee;
import gestion.rh.arab.entities.Manager;
import gestion.rh.arab.entities.Rh;
import gestion.rh.arab.entities.TypeReponse;
import gestion.rh.arab.entities.User;
import gestion.rh.arab.repo.DemandeCongeeRepo;
import gestion.rh.arab.repo.DemandeRepository;
import gestion.rh.arab.repo.EmployeeRepo;
import gestion.rh.arab.repo.ManagerRepository;
import gestion.rh.arab.repo.RHRepository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;




@Service

public class DemandeCongeeServiceImpl implements DemandeCongeeService {

	 @Autowired
	    EmployeeRepo employeeRepository;
	    @Autowired
	    ManagerRepository managerRepository;
	    @Autowired
	    DemandeRepository demandeRepository;
	    @Autowired
	    RHRepository rhRepository;
	    @Autowired
	    DemandeCongeeRepo demandeCongeeRepository;
		
	    
	    
	    
	    @Override
		public DemandeCongee addDemandeEmployee(DemandeCongee demandeCongee, Long employeeId) {
	    	double soldcongee=0;
	        Employee employee = employeeRepository.findById(employeeId) .orElseThrow(() -> new IllegalArgumentException("Employee not found for ID: " + employeeId));
	        double daysDifference = ChronoUnit.DAYS.between(parseDate(demandeCongee.getDateDebut()),parseDate(demandeCongee.getDateFin()));

	        if(demandeCongee.getSeanceDebut().equals(demandeCongee.getSeanceFin())){
	            soldcongee = daysDifference;
	        }else if(demandeCongee.getSeanceDebut().equals("Matin") && demandeCongee.getSeanceFin().equals("Midi") ){
	            soldcongee = daysDifference + 0.5;
	        }else if(demandeCongee.getSeanceDebut().equals("Midi") && demandeCongee.getSeanceFin().equals("Matin")){
	            soldcongee = daysDifference - 0.5;
	        }
	        if (employee.getCongeeBalance()>=soldcongee){
	            demandeCongee.setDemandeEmployee(employee);
	            demandeCongee.setReponseManager(TypeReponse.ENCOURS);
	            demandeCongee.setReponseRh(TypeReponse.ENCOURS);
	        }else {
	            throw new IllegalStateException("Congee balance < soldCongee");

	        }
	        return demandeCongeeRepository.save(demandeCongee);
		}
		@Override
		public DemandeCongee addDemandeManager(DemandeCongee demandeCongee, Long managerId) {
			double soldcongee=0;
	        Manager manager = managerRepository.findById(managerId).orElse(null);
	        double daysDifference = ChronoUnit.DAYS.between(parseDate(demandeCongee.getDateDebut()),parseDate(demandeCongee.getDateFin()));

	        if(demandeCongee.getSeanceDebut().equals(demandeCongee.getSeanceFin())){
	            soldcongee = daysDifference;
	        }else if(demandeCongee.getSeanceDebut().equals("Matin") && demandeCongee.getSeanceFin().equals("Midi") ){
	            soldcongee = daysDifference + 0.5;
	        }else if(demandeCongee.getSeanceDebut().equals("Midi") && demandeCongee.getSeanceFin().equals("Matin")){
	            soldcongee = daysDifference - 0.5;
	        }
	        if (manager.getCongeeBalance() >= soldcongee){
	            demandeCongee.setDemandeManager(manager);
	            demandeCongee.setReponseRh(TypeReponse.ENCOURS);

	        }else {
	            throw new IllegalStateException("Congee balance < soldCongee");

	        }

	        return demandeCongeeRepository.save(demandeCongee);
		}
		@Override
		public DemandeCongee addDemandeRh(DemandeCongee demandeCongee, Long rhId) {
			 Rh rh = rhRepository.findById(rhId).orElse(null);
		        demandeCongee.setDemandeRh(rh);
		        return demandeCongeeRepository.save(demandeCongee);
		    }
		
		@Override
		 public ResponseEntity<DemandeCongee> acceptByManager(Long id, Long managerId) {
			 DemandeCongee existingDemande = getDemandeById(id);
		        if (existingDemande.getReponseManager() == TypeReponse.ENCOURS ) {
		            if (existingDemande.getDemandeEmployee().getResponsableEmployee().getId() == managerId){
		            existingDemande.setReponseManager(TypeReponse.ACCEPTER_BY_MANAGER);
		            demandeCongeeRepository.save(existingDemande);
		            }else{
		                throw new IllegalStateException("THIS IS NOT THE MANAGER OF THIS EMPLOYEE");
		            }
		        } else {
		            throw new IllegalStateException("Demande  is not pending for approval");
		        }
		        return ResponseEntity.ok(existingDemande);
			
		}
		@Override
		public ResponseEntity<DemandeCongee> refuseByManager(Long id, Long managerId) {
			 DemandeCongee existingDemande = getDemandeById(id);
		        if (existingDemande.getReponseManager() == TypeReponse.ENCOURS ) {
		            if (existingDemande.getDemandeEmployee().getResponsableEmployee().getId() == managerId){
		            existingDemande.setReponseManager(TypeReponse.REFUSER_BY_MANAGER);
		            demandeCongeeRepository.save(existingDemande);
		            }
		            else{
		                throw new IllegalStateException("THIS IS NOT THE MANAGER OF THIS EMPLOYEE");
		            }
		        } else {
		            throw new IllegalStateException("Demande Conge is not pending for approval");
		        }
		        return ResponseEntity.ok(existingDemande);
		        
			
		}
		@Override
		public ResponseEntity<DemandeCongee> acceptByRH(Long id) {
		    DemandeCongee existingDemandeConge = getDemandeById(id);

		    if (existingDemandeConge.getReponseManager() == TypeReponse.ACCEPTER_BY_MANAGER &&
		            (existingDemandeConge.getReponseRh() == TypeReponse.ENCOURS || existingDemandeConge.getReponseManager() == null)) {

		        double daysDifference = ChronoUnit.DAYS.between(parseDate(existingDemandeConge.getDateDebut()), parseDate(existingDemandeConge.getDateFin()));
		        double soldCongee = calculateSoldCongee(existingDemandeConge.getSeanceDebut(), existingDemandeConge.getSeanceFin(), daysDifference);

		        existingDemandeConge.setReponseRh(TypeReponse.ACCEPTER_BY_RH);

		        if (existingDemandeConge.getDemandeEmployee() != null) {
		            updateCongeeBalance(existingDemandeConge.getDemandeEmployee(), soldCongee);
		        }

		        if (existingDemandeConge.getDemandeManager() != null) {
		            updateCongeeBalance(existingDemandeConge.getDemandeManager(), soldCongee);
		        }

		        demandeCongeeRepository.save(existingDemandeConge);
		    } else {
		        throw new IllegalStateException("Demande Conge is not approved by the manager yet");
		    }

		    return ResponseEntity.ok(existingDemandeConge);
		}

		private double calculateSoldCongee(String seanceDebut, String seanceFin, double daysDifference) {
		    if (seanceDebut.equals(seanceFin)) {
		        return daysDifference;
		    } else if (seanceDebut.equals("Matin") && seanceFin.equals("Midi")) {
		        return daysDifference + 0.5;
		    } else if (seanceDebut.equals("Midi") && seanceFin.equals("Matin")) {
		        return daysDifference - 0.5;
		    } else {
		        return 0; // Handle the case when seanceDebut and seanceFin are not valid.
		    }
		}

		private void updateCongeeBalance(User user, double soldCongee) {
		    double userSold = user.getCongeeBalance() - soldCongee;
		    user.setCongeeBalance(userSold);

		    if (user instanceof Employee) {
		        Employee employee = (Employee) user;
		        employeeRepository.save(employee);
		    } else if (user instanceof Manager) {
		        Manager manager = (Manager) user;
		        managerRepository.save(manager);
		    }
		}
	    public LocalDate parseDate(String dateString) {
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	        LocalDate date = LocalDate.parse(dateString, formatter);
	        return date;
	    }
			
		
		@Override
		public ResponseEntity<DemandeCongee> refuseByRH(Long id) {
			 DemandeCongee existingDemandeConge = getDemandeById(id);
		        if (existingDemandeConge.getReponseManager() == TypeReponse.ACCEPTER_BY_MANAGER && existingDemandeConge.getReponseRh()==TypeReponse.ENCOURS || existingDemandeConge.getReponseManager()==null) {
		            existingDemandeConge.setReponseRh(TypeReponse.REFUSER_BY_RH);
		            demandeCongeeRepository.save(existingDemandeConge);
		        } else {
		            throw new IllegalStateException("Demande Conge is not approved by manager yet");
		        }
		        return ResponseEntity.ok(existingDemandeConge); 
			
		}
		@Override
		public void deleteDemandeById(Long id) {
			demandeCongeeRepository.deleteById(id);
			
		}
		@Override
		public DemandeCongee getDemandeById(Long id) {
			 Optional<DemandeCongee> demandeCongee = demandeCongeeRepository.findById(id);
		        return demandeCongee.isPresent()?demandeCongee.get():null;
		}
		@Override
		public List<DemandeCongee> getAllDemandesCongee() {
			 return demandeCongeeRepository.findAll();
		}
		@Override
		public List<DemandeCongee> getEmployeesDemandesCongeeByManagerId(Long managerId) {
			 return demandeCongeeRepository.findAll();
		}
		@Override
		public List<DemandeCongee> getEmployeesDemandesCongeeById(Long employeeId) {
			 return demandeCongeeRepository.findByDemandeEmployeeResponsableEmployeeId(employeeId);
		}
		
		@Override
		public List<DemandeCongee> getManagersDemandesCongeeById(Long managerId) {
			// TODO Auto-generated method stub
			 return demandeCongeeRepository.findByDemandeManagerId(managerId);
		}
		@Override
		public List<DemandeCongee> getRhsDemandesCongeeById(Long rhId) {
			return demandeCongeeRepository.findByDemandeRhId(rhId);
		}
		@Override
		public List<DemandeCongee> getAllDemandeCongeeWithEmployee() {
			 return demandeCongeeRepository.findAllDemandeCongeeWithEmployee();
		}
		@Override
		public List<DemandeCongee> getAllDemandeCongeeWithManager() {
			 return demandeCongeeRepository.findAllDemandeCongeeWithManager();
		}
		@Override
		public List<DemandeCongee> getAllDemandeCongeeWithRh() {
			 return demandeCongeeRepository.findAllDemandeCongeeWithRh();
		}
		@Override
		public List<Demande> getPendingCongeeDemandsByManager(Long managerId) {
			 return demandeRepository.findByReponseManagerAndDemandeManagerId(TypeReponse.ENCOURS, managerId);
		}
		@Override
		public List<Demande> getApprovedCongeeDemandsByManager(Long managerId) {
			return demandeRepository.findByReponseManagerAndDemandeManagerId(TypeReponse.ACCEPTER_BY_MANAGER, managerId);
		}
		
		@Override
		public List<Demande> getRefusedCongeeDemandsByManager(Long managerId) {
			return demandeRepository.findByReponseManagerAndDemandeManagerId(TypeReponse.REFUSER_BY_MANAGER, managerId);
	    }
		
		
		
		}
	    
	    
	    
		
	    
	   
	    
	    
	    
	    
	   
	    
	    
	    
	  
	


