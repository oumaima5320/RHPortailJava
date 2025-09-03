package gestion.rh.arab.Controller;

import java.util.List;

import java.util.Map;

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

import gestion.rh.arab.Service.ReclamationService;
import gestion.rh.arab.entities.Reclamation;

@RestController
@CrossOrigin("*")
@RequestMapping("/reclamations")
public class ReclamationController {
	
	
	 private  ReclamationService reclamationService;
	 
	 @Autowired
	    public ReclamationController(ReclamationService reclamationService) {
	        this.reclamationService = reclamationService;
	    }
	 @PostMapping("/employee/{employeeId}")
	    public ResponseEntity<Reclamation> addReclamationByEmployee(
	            @PathVariable Long employeeId,
	            @RequestBody Reclamation reclamation) {
	        Reclamation addedReclamation = reclamationService.addReclamationByEmployee(reclamation, employeeId);
	        return ResponseEntity.status(HttpStatus.CREATED).body(addedReclamation);
	    }

	
	    @PostMapping("/manager/{managerId}")
	    public ResponseEntity<Reclamation> addReclamationByManager(
	            @PathVariable Long managerId,
	            @RequestBody Reclamation reclamation) {
	        Reclamation addedReclamation = reclamationService.addReclamationByManager(reclamation, managerId);
	        return ResponseEntity.status(HttpStatus.CREATED).body(addedReclamation);
	    }

	    @PostMapping("/rh/{rhId}")
	    public ResponseEntity<Reclamation> addReclamationByRh(
	            @PathVariable Long rhId,
	            @RequestBody Reclamation reclamation) {
	        Reclamation addedReclamation = reclamationService.addReclamationByRh(reclamation, rhId);
	        return ResponseEntity.status(HttpStatus.CREATED).body(addedReclamation);
	    }

	    @GetMapping("/{reclamationId}")
	    public ResponseEntity<Reclamation> getReclamationById(@PathVariable Long reclamationId) {
	        Reclamation reclamation = reclamationService.getReclamationById(reclamationId);
	        return ResponseEntity.ok(reclamation);
	    }
	    
	    @GetMapping("/escalated/{rhId}")
	    public ResponseEntity<List<Reclamation>> getEscalatedReclamationsForRH(@PathVariable Long rhId) {
	        List<Reclamation> escalatedReclamations = reclamationService.getEscalatedReclamationsForRH(rhId);
	        return ResponseEntity.ok(escalatedReclamations);
	    }

	    @PutMapping("/{reclamationId}")
	    public ResponseEntity<Reclamation> updateReclamation(
	            @PathVariable Long reclamationId,
	            @RequestBody Reclamation reclamation) {
	        reclamation.setId(reclamationId);
	        Reclamation updatedReclamation = reclamationService.updateReclamation(reclamation);
	        return ResponseEntity.ok(updatedReclamation);
	    }

	    @DeleteMapping("/{reclamationId}")
	    public ResponseEntity<Void> deleteReclamation(@PathVariable Long reclamationId) {
	        reclamationService.deleteReclamation(reclamationId);
	        return ResponseEntity.noContent().build();
	    }

	    @PutMapping("/{reclamationId}/assignToHR/{rhId}")
	    public ResponseEntity<Reclamation> assignReclamationToHR(
	            @PathVariable Long reclamationId,
	            @PathVariable Long rhId) {
	        Reclamation assignedReclamation = reclamationService.assignReclamationToHR(reclamationId, rhId);
	        return ResponseEntity.ok(assignedReclamation);
	    }

	    @PutMapping("/{reclamationId}/assignToManager/{managerId}")
	    public ResponseEntity<Reclamation> assignReclamationToManager(
	            @PathVariable Long reclamationId,
	            @PathVariable Long managerId) {
	        Reclamation assignedReclamation = reclamationService.assignReclamationToManager(reclamationId, managerId);
	        return ResponseEntity.ok(assignedReclamation);
	    }

	    
	    @GetMapping("/manager/{managerId}/{reclamationId}")
	    public ResponseEntity<List<Reclamation>> getReclamationsByManager(@PathVariable Long managerId, @PathVariable Long reclamationId) {
	        List<Reclamation> reclamations = reclamationService.getReclamationsByManager(managerId, reclamationId);
	        return ResponseEntity.ok(reclamations);
	    }

	    @GetMapping("/rh/{rhId}/{reclamationId}")
	    public ResponseEntity<List<Reclamation>> getReclamationsByRH(@PathVariable Long rhId, @PathVariable Long reclamationId) {
	        List<Reclamation> reclamations = reclamationService.getReclamationsByRH(rhId, reclamationId);
	        return ResponseEntity.ok(reclamations);
	    }

	    
	    @GetMapping("/employee/{employeeId}/reclamations")
	    public ResponseEntity<List<Reclamation>> getReclamationsByEmployee(@PathVariable Long employeeId  ) {
	        List<Reclamation> reclamations = reclamationService.getReclamationsByEmployee(employeeId );
	        return ResponseEntity.ok(reclamations);
	    }

	    @GetMapping("/status/{typeReponse}")
	    public ResponseEntity<List<Reclamation>> getReclamationsByStatus(@PathVariable String typeReponse) {
	        List<Reclamation> reclamations = reclamationService.getReclamationsByStatus(typeReponse);
	        return ResponseEntity.ok(reclamations);
	    }

	    //@GetMapping("/type/{type}")
	    //public ResponseEntity<List<Reclamation>> getReclamationsByType(@PathVariable String type) {
	        //List<Reclamation> reclamations = reclamationService.getReclamationsByType(type);
	       // return ResponseEntity.ok(reclamations);
	    //}

	    @GetMapping("/countByStatus")
	    public ResponseEntity<Map<String, Integer>> countReclamationsByStatus() {
	        Map<String, Integer> countByStatus = reclamationService.countReclamationsByStatus();
	        return ResponseEntity.ok(countByStatus);
	    }

	    @PostMapping("/{reclamationId}/review/{managerId}")
	    public ResponseEntity<Void> reviewReclamation(
	            @PathVariable Long reclamationId,
	            @PathVariable Long managerId) {
	        reclamationService.reviewReclamation(reclamationId, managerId);
	        return ResponseEntity.noContent().build();
	    }

	    @PostMapping("/{reclamationId}/communicate/{managerId}")
	    public ResponseEntity<Void> communicateWithEmployee(
	            @PathVariable Long reclamationId,
	            @PathVariable Long managerId) {
	        reclamationService.communicateWithEmployee(reclamationId, managerId);
	        return ResponseEntity.noContent().build();
	    }

	    @PutMapping("/{reclamationId}/resolveByManager/{managerId}")
	    public ResponseEntity<Void> resolveReclamationByManager(
	            @PathVariable Long reclamationId,
	            @PathVariable Long managerId) {
	        reclamationService.resolveReclamationByManager(reclamationId, managerId);
	        return ResponseEntity.noContent().build();
	    }

	    @PutMapping("/{reclamationId}/escalateToHR/{managerId}/{rhId}")
	    public ResponseEntity<Void> escalateReclamationToHR(
	            @PathVariable Long reclamationId,
	            @PathVariable Long managerId,
	            @PathVariable Long rhId) {
	        reclamationService.escalateReclamationToHR(reclamationId, managerId, rhId);
	        return ResponseEntity.noContent().build();
	    }

	    @PostMapping("/{reclamationId}/reviewAndInterveneByHR/{rhId}")
	    public ResponseEntity<Void> reviewAndInterveneByHR(
	            @PathVariable Long reclamationId,
	            @PathVariable Long rhId) {
	        reclamationService.reviewAndInterveneByHR(reclamationId, rhId);
	        return ResponseEntity.noContent().build();
	    }

	    @PostMapping("/{reclamationId}/communicateByHR/{rhId}")
	    public ResponseEntity<Void> communicateWithEmployeeByHR(
	            @PathVariable Long reclamationId,
	            @PathVariable Long rhId) {
	        reclamationService.communicateWithEmployeeByHR(reclamationId, rhId);
	        return ResponseEntity.noContent().build();
	    }

	    @PostMapping("/{reclamationId}/resolveByHR/{rhId}")
	    public ResponseEntity<Void> resolveReclamationByHR(
	            @PathVariable Long reclamationId,
	            @PathVariable Long rhId) {
	        reclamationService.resolveReclamationByHR(reclamationId, rhId);
	        return ResponseEntity.noContent().build();
	    }

	    @GetMapping("/manager/{managerId}")
	    public ResponseEntity<List<Reclamation>> getAllEmployeeReclamationByManager(@PathVariable Long managerId) {
	        List<Reclamation> reclamations = reclamationService.getAllEmployeeReclamationByManager(managerId);
	        return new ResponseEntity<>(reclamations, HttpStatus.OK);
	    }
	    @PostMapping("/{reclamationId}/close")
	    public ResponseEntity<Void> closeReclamation(@PathVariable Long reclamationId) {
	        reclamationService.closeReclamation(reclamationId);
	        return ResponseEntity.noContent().build();
	    }
	    
	    

}
