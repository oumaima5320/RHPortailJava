package gestion.rh.arab.Controller;

import java.util.List;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import gestion.rh.arab.Service.EmployeService;

import gestion.rh.arab.entities.Employee;
import gestion.rh.arab.repo.EmployeeRepo;



@RestController
@RequestMapping("/employees")
@CrossOrigin("*")
public class EmployeeController {
	
@Autowired
EmployeService employeService;
@Autowired
EmployeeRepo employeeRepository;
@Autowired
PasswordEncoder encoder;



// ----------------------------------------------------ADMIN-------------------------------------------------------//

@PostMapping("/addemployee")
public Object addEmployee(@RequestBody Employee employee) {
	employee.setPassword(encoder.encode(employee.getPassword()));
	Employee savedEmployee = employeService.addEmployee(employee);
	return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);
}
	
@PutMapping("/{employeeId}")
public Employee updateEmployee( @RequestBody Employee updatedEmployee) {
	return employeService.updateEmployee(updatedEmployee);
}

// WORK SUCCESS
@DeleteMapping("/{id}")
public void deleteEmployeeById(@PathVariable Long id) {
	employeService.deleteEmployeeById(id);
}

@GetMapping("/getall/employees")
public List<Employee> getAllEmployees() {
    return employeService.getAllEmployees();
}


//------------------------------------------------RH-----------------------------------------------------//

	// WORK SUCCESS
	@PostMapping("/{employeeId}/addmanagertoemployee/{managerId}")
	public ResponseEntity<String> addEmployeeToManager(@PathVariable Long employeeId, @PathVariable Long managerId) {
		employeService.addEmployeeToManager(employeeId, managerId);
		return ResponseEntity.ok("Employee successfully added to manager.");
	}

	// WORK SUCCESS
	@PutMapping("/{employeeId}/updatemanagerfromemployee/{newManagerId}")
	public ResponseEntity<String> updateEmployeeManager(@PathVariable Long employeeId,
			@PathVariable Long newManagerId) {
		employeService.updateEmployeeManager(employeeId, newManagerId);
		return ResponseEntity.ok("Employee's manager updated successfully.");
	}

	// WORK SUCCESS
	@DeleteMapping("/{employeeId}/deletemanagerfromemployee")
	public ResponseEntity<String> deleteEmployeeManager(@PathVariable Long employeeId) {
		employeService.deleteEmployeeManager(employeeId);
		return ResponseEntity.ok("Employee's manager deleted successfully.");
	}

	// WORK SUCCESS
	@GetMapping("/{id}")
	public Object getEmployeeById(@PathVariable Long id) {
		Employee employeeExist = employeService.getEmployeeById(id);
		return ResponseEntity.status(HttpStatus.CREATED).body(employeeExist);
	}

	// WORK SUCCESS
	// ALSO MANAGER
	@GetMapping("/manager/{managerId}")
	public Object getEmployeeManager(@PathVariable Long managerId) {
		List<Employee> employeesManager = employeService.getAllEmployeesByManager(managerId);
		return ResponseEntity.status(HttpStatus.CREATED).body(employeesManager);
	}

	@GetMapping("/employeeteam/{employeesId}")
	public Object getEmployeeEmployee(@PathVariable Long employeesId) {
		List<Employee> employeesManager = employeService.getAllEmployeesByEmployee(employeesId);
		return ResponseEntity.status(HttpStatus.CREATED).body(employeesManager);
	}

	// WORK SUCCESS
	// ALSO MANAGER
	@GetMapping("/{managerId}/manager/{employeeId}")
	public Object getEmployeeByManagerAndEmployeeId(@PathVariable Long managerId, @PathVariable Long employeeId) {
		return employeService.getEmployeeByManagerId(managerId, employeeId);
	}

	// WORK SUCCESS
	@PostMapping("/{employeeId}/addemployeetoservice/{departementId}")
	public ResponseEntity<String> addEmployeeToService(@PathVariable Long employeeId, @PathVariable Long departementId) {
		employeService.addEmployeeToDepartement(employeeId, departementId);
		return ResponseEntity.ok("Employee successfully added to service.");
	}

	// WORK SUCCESS
	@PutMapping("/{employeeId}/updateemployeeservice/{newServiceId}")
	public ResponseEntity<String> updateEmployeeService(@PathVariable Long employeeId,
			@PathVariable Long newServiceId) {
		employeService.updateEmployeeDepartement(employeeId, newServiceId);
		return ResponseEntity.ok("Employee's service updated successfully.");
	}

	// WORK SUCCESS
	@DeleteMapping("/{employeeId}/deleteemployeefromservice")
	public ResponseEntity<String> deleteEmployeeService(@PathVariable Long employeeId) {
		employeService.deleteEmployeeDepartement(employeeId);
		return ResponseEntity.ok("Employee's service deleted successfully.");
	}

	// WORK SUCCESS
	@GetMapping("/service/{serviceId}")
	public Object getEmployeeService(@PathVariable Long serviceId) {
		List<Employee> employeesService = employeService.getAllEmployeesByDepartementId(serviceId);
		return ResponseEntity.status(HttpStatus.CREATED).body(employeesService);
	}

	//WORK SUCCESS
	@GetMapping("/{employeeId}/service/{serviceId}")
	public ResponseEntity<Employee> getEmployeeByServiceIdAndEmployeeId(@PathVariable Long serviceId,
			@PathVariable Long employeeId) {
		Employee employee = employeService.getEmployeeByDepartementId(serviceId, employeeId);
		return ResponseEntity.status(HttpStatus.OK).body(employee);

	}

	// WORK SUCCESS
	@GetMapping
	public Object getEmployees() {
		List<Employee> employeeExist = employeService.getAllEmployees();
		return ResponseEntity.status(HttpStatus.CREATED).body(employeeExist);
	}

	// ----------------------------------------------------EMPLOYEE-------------------------------------------------------//
	// WORK SUCCESS
	@PatchMapping("/{id}/password")
	public Object updatePassword(@PathVariable Long id, @RequestBody Employee employee) {
		Employee existingEmployee = employeService.getEmployeeById(id);
		if (existingEmployee == null) {
			return ResponseEntity.notFound().build();
		}
		existingEmployee.setPassword(employee.getPassword());
		employeService.updatePassword(existingEmployee);
		return ResponseEntity.status(HttpStatus.OK).body(existingEmployee);
	}

}
