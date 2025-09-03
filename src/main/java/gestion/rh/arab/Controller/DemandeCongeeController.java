package gestion.rh.arab.Controller;

import java.time.LocalDate;


import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import gestion.rh.arab.Service.DemandeCongeeService;
import gestion.rh.arab.entities.Demande;
import gestion.rh.arab.entities.DemandeCongee;
import gestion.rh.arab.entities.TypeReponse;
import gestion.rh.arab.entities.User;

@RestController
@RequestMapping("/api/demandecongee")
@CrossOrigin("*")
public class DemandeCongeeController {
	
	
	@Autowired
    private DemandeCongeeService demandeCongeeService;
	 
	
	@PostMapping("/employee/{employeeId}")
	    public ResponseEntity<DemandeCongee> addDemandeEmployee(@RequestBody DemandeCongee demandeCongee, @PathVariable Long employeeId) {
	        DemandeCongee savedDemandeCongee = demandeCongeeService.addDemandeEmployee(demandeCongee, employeeId);
	        return ResponseEntity.ok(savedDemandeCongee);
	    }

	    @PostMapping("/manager/{managerId}")
	    public ResponseEntity<DemandeCongee> addDemandeManager(@RequestBody DemandeCongee demandeCongee, @PathVariable Long managerId) {
	        DemandeCongee savedDemandeCongee = demandeCongeeService.addDemandeManager(demandeCongee, managerId);
	        return ResponseEntity.ok(savedDemandeCongee);
	    }

	    @PostMapping("rh/{rhId}")
	    public ResponseEntity<DemandeCongee> addDemandeRh(@RequestBody DemandeCongee demandeCongee, @PathVariable Long rhId) {
	        DemandeCongee savedDemandeCongee = demandeCongeeService.addDemandeRh(demandeCongee, rhId);
	        return ResponseEntity.ok(savedDemandeCongee);
	    }
	    @DeleteMapping("/{id}")
	    public ResponseEntity<DemandeCongee> deleteDemandeById(@PathVariable Long id) {
	        DemandeCongee deletedDemandeCongee = demandeCongeeService.getDemandeById(id); // Fetch the demande to be deleted
	        demandeCongeeService.deleteDemandeById(id); // Delete the demande from the database
	        return ResponseEntity.ok(deletedDemandeCongee); // Return the deleted demande as part of the response
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<DemandeCongee> getDemandeById(@PathVariable Long id) {
	        DemandeCongee demandeCongee = demandeCongeeService.getDemandeById(id);
	        if (demandeCongee != null) {
	            return ResponseEntity.ok(demandeCongee);
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }
	    @GetMapping
	    public ResponseEntity<List<DemandeCongee>> getAllDemandesCongee() {
	        List<DemandeCongee> demandeCongees = demandeCongeeService.getAllDemandesCongee();
	        return ResponseEntity.ok(demandeCongees);
	    }

	    @PutMapping("/manager/{managerId}/accept/{id}")
	    public ResponseEntity<String> acceptByManager(@PathVariable Long id ,@PathVariable Long managerId) {
	        demandeCongeeService.acceptByManager(id,managerId);
	        return ResponseEntity.ok("Demande Conge has been accepted by manager.");
	    }

	    @PutMapping("/manager/{managerId}/refuse/{id}")
	    public ResponseEntity<String> refuseByManager(@PathVariable Long id ,@PathVariable Long managerId) {
	        demandeCongeeService.refuseByManager(id,managerId);
	        return ResponseEntity.ok("Demande Conge has been refused by manager.");
	    }

	    @PutMapping("/rh/accept/{id}")
	    public ResponseEntity<String> acceptByRH(@PathVariable Long id) {
	        demandeCongeeService.acceptByRH(id);
	        return ResponseEntity.ok("Demande Conge has been accepted by RH.");
	    }

	    @PutMapping("/rh/refuse/{id}")
	    public ResponseEntity<String> refuseByRH(@PathVariable Long id) {
	        demandeCongeeService.refuseByRH(id);
	        return ResponseEntity.ok("Demande Conge has been refused by RH.");
	    }

	    @GetMapping("/employeesByManager/{managerId}")
	    public ResponseEntity<List<DemandeCongee>> getAllEmployeesDemandeCongeesByManager(@PathVariable Long managerId) {
	        List<DemandeCongee> demandes = demandeCongeeService.getEmployeesDemandesCongeeByManagerId(managerId);
	        if (demandes.isEmpty()) {
	            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	        }
	        return new ResponseEntity<>(demandes, HttpStatus.OK);
	    }

	    @GetMapping("/employee/{employeeId}")
	    public ResponseEntity<List<DemandeCongee>> getAllEmployeesDemandeCongeesById(@PathVariable Long employeeId) {
	        List<DemandeCongee> demandes = demandeCongeeService.getEmployeesDemandesCongeeById(employeeId);
	        if (demandes.isEmpty()) {
	            // If no demandes found, return 404 (NOT FOUND) response
	            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	        }
	        // If demandes found, return them with 200 (OK) response
	        return new ResponseEntity<>(demandes, HttpStatus.OK);
	    }


	    @GetMapping("/manager/{managerId}")
	    public ResponseEntity<List<DemandeCongee>> getAllManagersDemandeCongeesById(@PathVariable Long managerId) {
	        List<DemandeCongee> demandes = demandeCongeeService.getManagersDemandesCongeeById(managerId);
	        if (demandes.isEmpty()) {
	            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	        }
	        return new ResponseEntity<>(demandes, HttpStatus.OK);
	    }

	    @GetMapping("/rh/{rhId}")
	    public ResponseEntity<List<DemandeCongee>> getAllRhsDemandeCongeesById(@PathVariable Long rhId) {
	        List<DemandeCongee> demandes = demandeCongeeService.getRhsDemandesCongeeById(rhId);
	        if (demandes.isEmpty()) {
	            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	        }
	        return new ResponseEntity<>(demandes, HttpStatus.OK);
	    }

	    @GetMapping("/employees")
	    public ResponseEntity<List<DemandeCongee>> getAllDemandeCongeeWithEmployee() {
	        List<DemandeCongee> demandeCongees = demandeCongeeService.getAllDemandeCongeeWithEmployee();
	        return new ResponseEntity<>(demandeCongees, HttpStatus.OK);
	    }

	    
	    //cbon
	    @GetMapping("/managers")
	    public ResponseEntity<List<DemandeCongee>> getAllDemandeCongeeWithManager() {
	        List<DemandeCongee> demandeCongees = demandeCongeeService.getAllDemandeCongeeWithManager();
	        return new ResponseEntity<>(demandeCongees, HttpStatus.OK);
	    }

	    //cboon
	    @GetMapping("/rhs")
	    public ResponseEntity<List<DemandeCongee>> getAllDemandeCongeeWithRh() {
	        List<DemandeCongee> demandeCongees = demandeCongeeService.getAllDemandeCongeeWithRh();
	        return new ResponseEntity<>(demandeCongees, HttpStatus.OK);
	    }
//cbon
	    @GetMapping("/demande/pending/{managerId}")
	    public ResponseEntity<List<Demande>> getPendingCongeeDemandsByManager(@PathVariable Long managerId) {
	        List<Demande> demands = demandeCongeeService.getPendingCongeeDemandsByManager(managerId);
	        return new ResponseEntity<>(demands, HttpStatus.OK);
	    }

	    //cbon
	    @GetMapping("/demande/approved/{managerId}")
	    public ResponseEntity<List<Demande>> getApprovedCongeeDemandsByManager(@PathVariable Long managerId) {
	        List<Demande> demands = demandeCongeeService.getApprovedCongeeDemandsByManager(managerId);
	        return new ResponseEntity<>(demands, HttpStatus.OK);
	    }
//cbon
	    @GetMapping("/demande/refused/{managerId}")
	    public ResponseEntity<List<Demande>> getRefusedCongeeDemandsByManager(@PathVariable Long managerId) {
	        List<Demande> demands = demandeCongeeService.getRefusedCongeeDemandsByManager(managerId);
	        return new ResponseEntity<>(demands, HttpStatus.OK);
	    }
    
}
