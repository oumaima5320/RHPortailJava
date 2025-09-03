package gestion.rh.arab.Service;

import java.util.HashSet;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import gestion.rh.arab.entities.Demande;
import gestion.rh.arab.entities.DemandeCongee;
import gestion.rh.arab.entities.Departement;
import gestion.rh.arab.entities.Employee;
import gestion.rh.arab.entities.Manager;
import gestion.rh.arab.entities.Role;
import gestion.rh.arab.repo.DemandeCongeeRepo;
import gestion.rh.arab.repo.DemandeRepository;
import gestion.rh.arab.repo.DepartementRepo;
import gestion.rh.arab.repo.EmployeeRepo;
import gestion.rh.arab.repo.ManagerRepository;
import gestion.rh.arab.repo.UserRepo;

@Service
public class EmployeServiceImpl implements EmployeService{

	@Autowired
	EmployeeRepo employeerepository;
	@Autowired
	ManagerRepository managerrepository;
	@Autowired
	DepartementRepo departementrepository;
	
	@Autowired
	DemandeRepository demanderepo;
	
	@Autowired
	UserRepo userRepository;
	
	@Autowired
	PasswordEncoder encoder;
	
	
	

	@Override
	public Employee addEmployee(Employee employee) {
		// TODO Auto-generated method stub
		
		if (userRepository.existsByEmail(employee.getEmail())) {
			throw new IllegalArgumentException("Error: Email is already taken!");
		}
		if(userRepository.existsByMatricule(employee.getMatricule())){
			throw new IllegalArgumentException("Error: Matricule is already taken!");
		}
		Set<Role> roles = new HashSet<>();
		Role employeeRole = Role.employee;  // Assuming you have an enum called Role with EMPLOYEE as one of its values
		roles.add(employeeRole);
		employee.setRole(roles);
		
		 if (employee.getDepartementEmployee() != null) {
		        Optional<Departement> department = departementrepository.findById(employee.getDepartementEmployee().getId());

		        if (!department.isPresent()) {
		            throw new IllegalArgumentException(
		                    "Error: Department with id " + employee.getDepartementEmployee().getId() + " not found!");
		        }

		        Manager departmentManager = department.get().getResponsableService();
		        if (departmentManager != null) {
		            employee.setResponsableEmployee(departmentManager);
		            departmentManager.getEmployeeManager().add(employee);
		        }
		
		        employee.setDepartementEmployee(employee.getDepartementEmployee());
		        employeerepository.save(employee);
		    }

		    return employeerepository.save(employee);
	}
		
		
		
		
		
		

	@Override
	public void deleteEmployeeById(Long id) {
		Employee employee = employeerepository.findById(id).orElse(null);
		if (employee == null) {
			throw new IllegalArgumentException("Error: Employee with ID " + id + " not found!");
		}
		List<Demande> demands = employee.getEmployeesDemande();
		demanderepo.deleteAll(demands);
		employeerepository.deleteById(id);
		
	}

	@Override
	public Employee updateEmployee(Employee updatedEmployee) {
		Long employeeId = updatedEmployee.getId();
		Employee employee = employeerepository.findById(employeeId).orElse(null);

		if (employee == null) {
			throw new IllegalArgumentException("Error: Employee with ID " + employeeId + " not found!");
		}
		        // Update the fields of the existing employee with the new values
		employee.setFirstname(updatedEmployee.getFirstname());
		employee.setLastname(employee.getLastname());
		employee.setEmail(employee.getEmail());
		employee.setCongeDuration(employee.getCongeDuration());
		employee.setNumeroTelephone(employee.getNumeroTelephone());
		employee.setPassword(employee.getPassword());
		employee.setAdresse(employee.getAdresse());
		employee.setMatricule(employee.getMatricule());
		employee.setSalaire(employee.getSalaire());
		employee.setDepartementEmployee(employee.getDepartementEmployee());
		employee.setAuthorisationBalance(employee.getAuthorisationBalance());

		String newPassword = updatedEmployee.getPassword();
		if (newPassword != null && !newPassword.isEmpty()) {
			employee.setPassword(encoder.encode(newPassword));
		}

		if (updatedEmployee.getResponsableEmployee() != null) {
			Manager manager = managerrepository.findById(updatedEmployee.getResponsableEmployee().getId())
					.orElse(null);
			if (manager == null) {
				throw new IllegalArgumentException("Error: Manager with ID "
						+ updatedEmployee.getResponsableEmployee().getId() + " not found!");
			}
			employee.setResponsableEmployee(manager);
		}
		if (updatedEmployee.getDepartementEmployee().getId() != employee.getDepartementEmployee().getId()) {
			Departement service = departementrepository.findById(updatedEmployee.getDepartementEmployee().getId()).orElse(null);
			if (service == null) {
				throw new IllegalArgumentException(
						"Error: Service with ID " + updatedEmployee.getDepartementEmployee().getId() + " not found!");
			}
			employee.setDepartementEmployee(service);
			if (service.getResponsableService() != null) {
				employee.setResponsableEmployee(service.getResponsableService());
			}
		}
		return employeerepository.save(employee);
	}

	@Override
	public Employee getEmployeeById(Long id) {
		return null;
	}

	@Override
	public void addEmployeeToManager(Long employeeId, Long managerId) {
		Employee employee = employeerepository.findById(employeeId).orElse(null);

		Manager manager = managerrepository.findById(managerId).orElse(null);
		 if (employee != null && manager != null) {
		        employee.setResponsableEmployee(manager);

		        Departement department = manager.getDepartement();
		        employee.setDepartementEmployee(department);

		        employeerepository.save(employee);
		    }
	}

	@Override
	public void updateEmployeeManager(Long employeeId, Long newManagerId) {
		Employee employee = employeerepository.findById(employeeId).orElse(null);

		Manager newManager = managerrepository.findById(newManagerId).orElse(null);
		employee.setResponsableEmployee(newManager);
		employeerepository.save(employee);

		Departement newService = newManager.getDepartement();
		employee.setDepartementEmployee(newService);
		employeerepository.save(employee);
		
	}

	@Override
	public void deleteEmployeeManager(Long employeeId) {
		Employee employee = employeerepository.findById(employeeId).orElse(null);
		employee.setResponsableEmployee(null);
		employeerepository.save(employee);
		
	}

	@Override
	public List<Employee> getAllEmployees() {
		return employeerepository.findAll();
	}

	@Override
	public List<Employee> getAllEmployeesByManager(Long managerId ) {
		Manager manager = managerrepository.findById(managerId).orElse(null);
		return employeerepository.findByResponsableEmployee(manager);
	}

	@Override
	public List<Employee> getAllEmployeesByEmployee(Long employeeId) {
		Long managerId;
		Employee employee = employeerepository.findById(employeeId).orElse(null);
		if (employee==null) {
			 throw new IllegalArgumentException("Employee with ID " + employeeId + " not found!");
			
		}
		
		managerId = employee.getResponsableEmployee().getId();
		
		Manager manager = managerrepository.findById(managerId).orElse(null);
		 if (manager == null) {
			 throw new IllegalArgumentException("Manager with ID " + managerId + " not found!"); 
		 }
		return employeerepository.findByResponsableEmployee(manager);
	}

	
	@Override
	public Employee getEmployeeByManagerId(Long managerId, Long employeeId) {
		Manager manager = managerrepository.findById(managerId).orElse(null);
		Employee employee = employeerepository.findById(employeeId).orElse(null);

		if (employee == null || !employee.getResponsableEmployee().equals(manager)) {
			throw new IllegalArgumentException("Error: Employee not found or not associated with this manager!");
		}
		return employee;
	}

	@Override
	public void addEmployeeToDepartement(Long employeeId, Long DepartementId) {
		Employee employee = employeerepository.findById(employeeId).orElse(null);
		Departement services = departementrepository.findById(DepartementId).orElse(null);

		employee.setDepartementEmployee(services);
		employeerepository.save(employee);

		Manager manager = services.getResponsableService();
		employee.setResponsableEmployee(manager);
		employeerepository.save(employee);
		
	}

	@Override
	public void updateEmployeeDepartement(Long employeeId, Long newDepartementId) {
		Employee employee = employeerepository.findById(employeeId).orElse(null);
		Departement newService = departementrepository.findById(newDepartementId).orElse(null);

		employee.setDepartementEmployee(newService);
		employeerepository.save(employee);

		Manager newManager = newService.getResponsableService();
		employee.setResponsableEmployee(newManager);
		employeerepository.save(employee);
		
	}

	@Override
	public void deleteEmployeeDepartement(Long employeeId) {
		Employee employee = employeerepository.findById(employeeId).orElse(null);

		employee.setDepartementEmployee(null);
		employeerepository.save(employee);

		employee.setResponsableEmployee(null);
		employeerepository.save(employee);
		
	}

	@Override
	public Employee getEmployeeByDepartementId(Long DepartementId, Long employeeId) {
		Departement service = departementrepository.findById(DepartementId).orElse(null);
		if (service == null) {
			throw new RuntimeException("Service not found");
		}

		Employee employee = employeerepository.findById(employeeId).orElse(null);
		if (employee == null) {
			throw new RuntimeException("Employee not found");
		}

		if (!service.getEmployees().contains(employee)) {
			throw new RuntimeException("Employee not associated with service");
		}

		return employee;
	}

	@Override
	public List<Employee> getAllEmployeesByDepartementId(Long DepartementId) {
		Departement services = departementrepository.findById(DepartementId).orElse(null);
		return employeerepository.findBydepartementEmployee(services);
	}

	@Override
	public void deleteEmployeeById(Integer id) {
		
	}

	
	
	@Override
	public void updatePassword(Employee employee) {
		// TODO Auto-generated method stub
		employee.setPassword(employee.getPassword());
		employeerepository.save(employee);
	}
	

}
