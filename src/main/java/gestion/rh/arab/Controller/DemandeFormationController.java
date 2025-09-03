package gestion.rh.arab.Controller;

import java.util.List;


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
import org.springframework.web.bind.annotation.RestController;

import gestion.rh.arab.Service.DemandeFormationService;
import gestion.rh.arab.entities.DemandeFormation;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/demandeformation")


public class DemandeFormationController {
	 @Autowired
	    private DemandeFormationService demandeFormationService;

	 
	 @PostMapping( "/employee/{employeeId}")
	    public ResponseEntity<DemandeFormation> addDemandeFormationEmployee(@RequestBody DemandeFormation demandeFormation, @PathVariable Long employeeId) {
	        DemandeFormation savedDemandeFormation = demandeFormationService.addDemandeEmployee(demandeFormation, employeeId);
	        return ResponseEntity.ok(savedDemandeFormation);
	    }

	    @PostMapping("/manager/{managerId}")
	    public ResponseEntity<DemandeFormation> addDemandeFormationManager(@RequestBody DemandeFormation demandeFormation, @PathVariable Long managerId) {
	        DemandeFormation savedDemandeFormation = demandeFormationService.addDemandeManager(demandeFormation, managerId);
	        return ResponseEntity.ok(savedDemandeFormation);
	    }

	    @PostMapping("/rh/{rhId}")
	    public ResponseEntity<DemandeFormation> addDemandeFormationRh(@RequestBody DemandeFormation demandeFormation, @PathVariable Long rhId) {
	        DemandeFormation savedDemandeFormation = demandeFormationService.addDemandeRh(demandeFormation, rhId);
	        return ResponseEntity.ok(savedDemandeFormation);
	    }
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteDemandeFormationById(@PathVariable Long id) {
	        demandeFormationService.deleteDemandeById(id);
	        return ResponseEntity.noContent().build();
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<DemandeFormation> getDemandeFormationById(@PathVariable Long id) {
	        DemandeFormation demandeFormation = demandeFormationService.getDemandeById(id);
	        if (demandeFormation != null) {
	            return ResponseEntity.ok(demandeFormation);
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }
	    @GetMapping("")
	    public ResponseEntity<List<DemandeFormation>> getAllDemandeFormation() {
	        List<DemandeFormation> demandeFormation = demandeFormationService.getAllDemandesFormation();
	        return ResponseEntity.ok(demandeFormation);
	    }

	    @PutMapping("/manager/{managerId}/accept/{id}")
	    public ResponseEntity<DemandeFormation> acceptDemandeFormationByManager(@PathVariable Long id ,@PathVariable Long managerId) {
	    	ResponseEntity<DemandeFormation> dem= demandeFormationService.acceptByManager(id,managerId);
	        return dem;
	    }

	    @PutMapping("/manager/{managerId}/refuse/{id}")
	    public ResponseEntity<DemandeFormation> refuseDemandeFormationByManager(@PathVariable Long id ,@PathVariable Long managerId) {
	    	ResponseEntity<DemandeFormation> dem=  demandeFormationService.refuseByManager(id,managerId);
	        return dem;
	    }
	    @GetMapping("/employeesByManager/{managerId}")
	    public ResponseEntity<List<DemandeFormation>> getAllEmployeesDemandeFormationByManager(@PathVariable Long managerId) {
	        List<DemandeFormation> demandes = demandeFormationService.getEmployeesDemandeFormationByManagerId(managerId);
	        if (demandes.isEmpty()) {
	            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	        }
	        return new ResponseEntity<>(demandes, HttpStatus.OK);
	    }

	    @GetMapping("/employee/{employeeId}")
	    public ResponseEntity<List<DemandeFormation>> getAllEmployeesDemandeFormationById(@PathVariable Long employeeId) {
	        List<DemandeFormation> demandes = demandeFormationService.getEmployeesDemandeFormationById(employeeId);
	        if (demandes.isEmpty()) {
	            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	        }
	        return new ResponseEntity<>(demandes, HttpStatus.OK);
	    }
	    @GetMapping("/manager/{managerId}")
	    public ResponseEntity<List<DemandeFormation>> getAllManagersDemandeFormationById(@PathVariable Long managerId) {
	        List<DemandeFormation> demandes = demandeFormationService.getManagersDemandeFormationById(managerId);
	        if (demandes.isEmpty()) {
	            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	        }
	        return new ResponseEntity<>(demandes, HttpStatus.OK);
	    }
	    @GetMapping("/rh/{rhId}")
	    public ResponseEntity<List<DemandeFormation>> getAllRhsDemandeFormationById(@PathVariable Long rhId) {
	        List<DemandeFormation> demandes = demandeFormationService.getRhsDemandeFormationById(rhId);
	        if (demandes.isEmpty()) {
	            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	        }
	        return new ResponseEntity<>(demandes, HttpStatus.OK);
	    }

	    @GetMapping("/employees")
	    public ResponseEntity<List<DemandeFormation>> getAllDemandeFormaWithEmployee() {
	        List<DemandeFormation> demandeFormations = demandeFormationService.getAllDemandeFormWithEmployee();
	        return new ResponseEntity<>(demandeFormations, HttpStatus.OK);
	    }

	    @GetMapping("/managers")
	    public ResponseEntity<List<DemandeFormation>> getAllDemandeFormaWithManager() {
	        List<DemandeFormation> demandeFormations = demandeFormationService.getAllDemandeFormWithManager();
	        return new ResponseEntity<>(demandeFormations, HttpStatus.OK);
	    }

	    @GetMapping("/rhs")
	    public ResponseEntity<List<DemandeFormation>> getAllDemandeFormaWithRh() {
	        List<DemandeFormation> demandeFormations = demandeFormationService.getAllDemandeFormWithRh();
	        return new ResponseEntity<>(demandeFormations, HttpStatus.OK);
	    }

	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
}
