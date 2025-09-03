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

import gestion.rh.arab.Service.DemandeAutorisationService;
import gestion.rh.arab.entities.DemandeAutorisation;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/demandeauthorisation")
public class DemandeAutorisationController {
	
	
	
	
	@Autowired
    private DemandeAutorisationService demandeAuthorisationService;

    @PostMapping("/employee/{employeeId}")
    public ResponseEntity<DemandeAutorisation> addDemandeAuthorisationEmployee(@RequestBody DemandeAutorisation demandeAuthorisation, @PathVariable Long employeeId) {
        DemandeAutorisation savedDemandeAuthorisation = demandeAuthorisationService.addDemandeEmployee(demandeAuthorisation, employeeId);
        return ResponseEntity.ok(savedDemandeAuthorisation);
    }

    @PostMapping("/manager/{managerId}")
    public ResponseEntity<DemandeAutorisation> addDemandeAuthorisationManager(@RequestBody DemandeAutorisation demandeAuthorisation, @PathVariable Long managerId) {
        DemandeAutorisation savedDemandeAuthorisation = demandeAuthorisationService.addDemandeManager(demandeAuthorisation, managerId);
        return ResponseEntity.ok(savedDemandeAuthorisation);
    }

    @PostMapping("/rh/{rhId}")
    public ResponseEntity<DemandeAutorisation> addDemandeAuthorisationRh(@RequestBody DemandeAutorisation demandeAuthorisation, @PathVariable Long rhId) {
        DemandeAutorisation savedDemandeAuthorisation = demandeAuthorisationService.addDemandeRh(demandeAuthorisation, rhId);
        return ResponseEntity.ok(savedDemandeAuthorisation);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDemandeAuthorisationEmployeeById(@PathVariable Long id) {
        demandeAuthorisationService.deleteDemandeById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DemandeAutorisation> getDemandeAuthorisationById(@PathVariable Long id) {
        DemandeAutorisation demandeAuthorisation = demandeAuthorisationService.getDemandeById(id);
        if (demandeAuthorisation != null) {
            return ResponseEntity.ok(demandeAuthorisation);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("")
    public ResponseEntity<List<DemandeAutorisation>> getAllDemandesAuthorisation() {
        List<DemandeAutorisation> demandeAuthorisations = demandeAuthorisationService.getAllDemandesAuthorisation();
        return ResponseEntity.ok(demandeAuthorisations);
    }

    @PutMapping("/manager/{managerId}/accept/{id}")
    public ResponseEntity<DemandeAutorisation> acceptDemandeFormationByManager(@PathVariable Long id ,@PathVariable Long managerId) {
    	ResponseEntity<DemandeAutorisation> dem= demandeAuthorisationService.acceptByManager(id,managerId);
        return dem;
    }

    @PutMapping("/manager/{managerId}/refuse/{id}")
    public ResponseEntity<String> refuseAuthorisationByManager(@PathVariable Long id ,@PathVariable Long managerId) {
        demandeAuthorisationService.refuseByManager(id,managerId);
        return ResponseEntity.ok("Demande Authorisation has been refused by manager.");
    }

    @PutMapping("/rh/accept/{id}")
    public ResponseEntity<String> acceptAuthorisationByRH(@PathVariable Long id) {
        demandeAuthorisationService.acceptByRH(id);
        return ResponseEntity.ok("Demande Authorisation has been accepted by RH.");
    }

    @PutMapping("/rh/refuse/{id}")
    public ResponseEntity<String> refuseAuthorisationByRH(@PathVariable Long id) {
        demandeAuthorisationService.refuseByRH(id);
        return ResponseEntity.ok("Demande Authorisation has been refused by RH.");
    }

    @GetMapping("/employeesByManager/{managerId}")
    public ResponseEntity<List<DemandeAutorisation>> getAllEmployeesDemandeAuthorisationByManager(@PathVariable Long managerId) {
        List<DemandeAutorisation> demandes = demandeAuthorisationService.getEmployeesDemandeAuthorisationByManagerId(managerId);
        if (demandes.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(demandes, HttpStatus.OK);
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<DemandeAutorisation>> getAllEmployeesDemandeAuthorisationById(@PathVariable Long employeeId) {
        List<DemandeAutorisation> demandes = demandeAuthorisationService.getEmployeesDemandeAuthorisationById(employeeId);
        if (demandes.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(demandes, HttpStatus.OK);
    }

    @GetMapping("/manager/{managerId}")
    public ResponseEntity<List<DemandeAutorisation>> getAllManagerssDemandeAuthorisationById(@PathVariable Long managerId) {
        List<DemandeAutorisation> demandes = demandeAuthorisationService.getManagersDemandeAuthorisationById(managerId);
        if (demandes.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(demandes, HttpStatus.OK);
    }

    @GetMapping("/rh/{rhId}")
    public ResponseEntity<List<DemandeAutorisation>> getAllRhsDemandeAuthorisationById(@PathVariable Long rhId) {
        List<DemandeAutorisation> demandes = demandeAuthorisationService.getRhsDemandeAuthorisationById(rhId);
        if (demandes.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(demandes, HttpStatus.OK);
    }

    @GetMapping("/employees")
    public ResponseEntity<List<DemandeAutorisation>> getAllDemandeAuthWithEmployee() {
        List<DemandeAutorisation> demandeAuthorisations = demandeAuthorisationService.getAllDemandeAuthoWithEmployee();
        return new ResponseEntity<>(demandeAuthorisations, HttpStatus.OK);
    }

    @GetMapping("/managers")
    public ResponseEntity<List<DemandeAutorisation>> getAllDemandeAuthWithManager() {
        List<DemandeAutorisation> demandeAuthorisations = demandeAuthorisationService.getAllDemandeAuthoWithManager();
        return new ResponseEntity<>(demandeAuthorisations, HttpStatus.OK);
    }

    @GetMapping("/rhs")
    public ResponseEntity<List<DemandeAutorisation>> getAllDemandeAuthWithRh() {
        List<DemandeAutorisation> demandeAuthorisations = demandeAuthorisationService.getAllDemandeAuthoWithRh();
        return new ResponseEntity<>(demandeAuthorisations, HttpStatus.OK);
    }

}
