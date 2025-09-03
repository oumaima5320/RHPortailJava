package gestion.rh.arab.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gestion.rh.arab.Service.ManagerService;
import gestion.rh.arab.entities.Departement;
import gestion.rh.arab.entities.Employee;
import gestion.rh.arab.entities.Manager;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/managers")
public class ManagerController {
	@Autowired
	private ManagerService managerService;
	@Autowired
	PasswordEncoder encoder;
	
	
	
	
	
	
	
	
	
	
	// -----------------------------------------------------ADMIN------------------------------------------------//
		// WORK SUCESS
		@PostMapping("/addmanager")
		public Object addManager(@RequestBody Manager manager) {
			manager.setPassword(encoder.encode(manager.getPassword()));

			Manager savedManager = managerService.addManager(manager);
			return ResponseEntity.status(HttpStatus.CREATED).body(savedManager);
		}

		@PutMapping("/{id}")
		public ResponseEntity<?> updateManager( @RequestBody Manager manager) {
			Manager updatedManager = managerService.updateManager(manager);

			return ResponseEntity.ok(updatedManager);
		}

		// WORK SUCCESS
		@DeleteMapping("/{id}")
		public void deleteManagerById(@PathVariable Long id) {
			managerService.deleteManagerById(id);
		}
		// --------------------------------------------------RH------------------------------------------------------//
		
		// WORK SUCCESS
		@GetMapping("/{id}")
		public Object getManagerById(@PathVariable("id") Long id) {
			Manager manager = managerService.getManagerById(id);
			return ResponseEntity.ok(manager);
		}

		// WORK SUCCESS
		@GetMapping
		public Object getAllManagers() {
			List<Manager> managers = managerService.getAllManagers();
			return ResponseEntity.ok(managers);
		}

		// WORK SUCCESS
		@PostMapping("/{managerId}/service/{serviceId}")
		public ResponseEntity<String> addManagerToService(@PathVariable Long managerId, @PathVariable Long serviceId) {
			managerService.addManagerToService(managerId, serviceId);
			return ResponseEntity.ok("Manager successfully added to service.");
		}

		// WORK SUCCESS
		@PutMapping("/{managerId}/updateservice/{newServiceId}")
		public ResponseEntity<String> updateManagerService(@PathVariable Long managerId, @PathVariable Long newServiceId) {
			managerService.updateManagerService(managerId, newServiceId);
			return ResponseEntity.ok("Manager's service updated successfully.");
		}

		// WORK SUCCESS
		@DeleteMapping("/{managerId}/deleteservice")
		public ResponseEntity<String> deleteEmployeeService(@PathVariable Long managerId) {
			managerService.deleteManagerFromService(managerId);
			return ResponseEntity.ok("Manager's service deleted successfully.");
		}

		// WORK SUCCESS
		@GetMapping("/{managerId}/service")
		public Object getManagerService(@PathVariable Long managerId) {
			try {
				Departement assignedService = managerService.getManagerServices(managerId);
				System.out.println("Manager with id = " + managerId + " has service" + assignedService);
				return new ResponseEntity<>(assignedService, HttpStatus.OK);
			} catch (Exception e) {
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		}

		// WORK SUCCESS
		@GetMapping("/{managerId}/employees")
		public Object getManagerEmployees(@PathVariable Long managerId) {
			try {
				List<Employee> assignedEmployees = managerService.getManagerEmployees(managerId);
				System.out.println("Manager with id = " + managerId + " has employees" + assignedEmployees);
				return ResponseEntity.status(HttpStatus.CREATED).body(assignedEmployees);
			} catch (Exception e) {
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		}
		
		
}
