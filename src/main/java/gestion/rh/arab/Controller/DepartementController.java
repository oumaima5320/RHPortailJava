package gestion.rh.arab.Controller;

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
import org.springframework.web.bind.annotation.RestController;

import gestion.rh.arab.Service.DepartementService;
import gestion.rh.arab.entities.Departement;



@RestController
@RequestMapping("/departements")
@CrossOrigin("*")

public class DepartementController {
	
	
	@Autowired
	private DepartementService servicesService;

	

	//@PutMapping("/{id}")
	//public ResponseEntity<Departement> updateDepartment(@PathVariable Integer id, @RequestBody Departement department) {
		//Optional<Departement> existingDepartment = departmentService.getDepartmentById(id);
		//if (existingDepartment.isPresent()) {
			//department.setId(id);
			//Departement updatedDepartment = departmentService.saveDepartment(department);
			//return new ResponseEntity<>(updatedDepartment, HttpStatus.OK);
		//} else {
			//return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		//}
	//}

	@GetMapping
	public List<Departement> getAllServices() {
		return servicesService.getAllServices();
	}
	
	// WORK SUCCESS
	@PostMapping
	public Object addService(@RequestBody Departement service) {
		Departement savedService = servicesService.addServices(service);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedService);
	}
	
	// DOSENT WORK
	@PutMapping("/{serviceId}")
	public Departement updateService( @RequestBody Departement updatedService) {
		return servicesService.updateService(updatedService);
	}
	
	// WORK SUCCESS
	@DeleteMapping("/{id}")
	public void deleteServiceById(@PathVariable Long id) {
		servicesService.deleteServicesById(id);
	}
	
	// WORK SUCCESS
	@GetMapping("/{serviceId}")
	public Object getServiceById(@PathVariable Long serviceId) {
		return servicesService.getServicesById(serviceId);
	}
	

}
