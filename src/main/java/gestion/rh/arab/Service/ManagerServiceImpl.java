package gestion.rh.arab.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import gestion.rh.arab.entities.Departement;
import gestion.rh.arab.entities.Employee;
import gestion.rh.arab.entities.Manager;
import gestion.rh.arab.repo.DemandeCongeeRepo;
import gestion.rh.arab.repo.DemandeRepository;
import gestion.rh.arab.repo.DepartementRepo;
import gestion.rh.arab.repo.EmployeeRepo;
import gestion.rh.arab.repo.ManagerRepository;
import gestion.rh.arab.repo.UserRepo;


@Service
public class ManagerServiceImpl implements ManagerService {

	
	@Autowired
	private ManagerRepository managerRepository;
	@Autowired
	private UserRepo userRepository;
	@Autowired
	private EmployeeRepo employeeRepository;
	@Autowired
	private DepartementService servicesService;
	@Autowired
	private DepartementRepo servicesRepository;
	
	@Autowired
	DemandeRepository demandeRepository;
	@Autowired
	PasswordEncoder encoder;

	
	
	
	
	
	
	
	
	@Override
	public Manager addManager(Manager manager) {
		// TODO Auto-generated method stub
		if (userRepository.existsByEmail(manager.getEmail()) ||
		        userRepository.existsByMatricule(manager.getMatricule())) 
		 {
		        throw new IllegalArgumentException("Error: Email, matricule, or username is already taken!");
		    }

		    if (manager.getDepartement() != null) {
		        Departement departement = servicesService.getServicesById(manager.getDepartement().getId());
		        if (departement == null) {
		            throw new IllegalArgumentException("Error: Service not found!");
		        }
		        if (departement.getResponsableService() != null) {
		            throw new IllegalArgumentException("Error: Service already has a manager assigned!");
		        }
		        manager.setDepartement(departement);
		        departement.setResponsableService(manager);
		    }

		    manager = managerRepository.save(manager);

		    List<Employee> employeesInService = employeeRepository.findBydepartementEmployee(manager.getDepartement());
		    for (Employee employee : employeesInService) {
		        if (employee.getResponsableEmployee() == null) {
		            employee.setResponsableEmployee(manager);
		            employeeRepository.save(employee);
		        }
		    }
		    System.out.println("Employees associated with manager: " + employeesInService);

		    return manager;
	}

	@Override
	public Manager updateManager(Manager manager) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteManagerById(Long id) {
		// TODO Auto-generated method stub
		
	}
	// -----------------------------------------------RH------------------------------------------------------//
	@Override
	public Manager addManagerToService(Long managerId, Long DepartementId) {
		{
			Manager manager = managerRepository.findById(managerId)
					.orElseThrow(() -> new IllegalArgumentException("Error: Manager not found!"));
			Departement departement = servicesService.getServicesById(DepartementId);
			if (departement == null) {
				throw new IllegalArgumentException("Error: Service not found!");
			}
			if (departement.getResponsableService() != null) {
				throw new IllegalArgumentException("Error: Service already has a manager assigned!");
			}
			departement.setResponsableService(manager);
			manager.setDepartement(departement);
			List<Employee> employeesInService = employeeRepository.findBydepartementEmployee(departement);
			for (Employee employee : employeesInService) {
				if (employee.getResponsableEmployee() == null) {
					employee.setResponsableEmployee(manager);
					employeeRepository.save(employee);
				}
			}
			return managerRepository.save(manager);
		}
	}

	@Override
	public Manager updateManagerService(Long managerId, Long DepartementId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Manager deleteManagerFromService(Long managerId) {
		Manager manager = managerRepository.findById(managerId)
				.orElseThrow(() -> new IllegalArgumentException("Error: Manager not found!"));
		Departement departement = manager.getDepartement();
		if (departement != null) {
			List<Employee> employeesInService = employeeRepository.findBydepartementEmployee(departement);
			for (Employee employee : employeesInService) {
				if (employee.getResponsableEmployee() == manager) {
					employee.setResponsableEmployee(null);
				}
			}
			departement.setResponsableService(null);
			manager.setDepartement(departement);
			employeeRepository.saveAll(employeesInService);
		}
		return managerRepository.save(manager);
	}

	@Override
	public List<Manager> getAllManagers() {
		return managerRepository.findAll();
	}

	@Override
	public Manager getManagerById(Long managerId) {
		Manager manager = managerRepository.findById(managerId).orElse(null);
		// Retrieve service information
		Departement departement = manager.getDepartement();
		// Retrieve employee information
		List<Employee> employees = manager.getEmployeeManager();
		// Set service and employee information to the manager entity
		manager.setDepartement(departement);
		manager.setEmployeeManager(employees);

		return manager;
	}

	@Override
	public Departement getManagerServices(Long managerId) throws Exception {
		// TODO Auto-generated method stub

		Manager manager = managerRepository.findById(managerId).orElseThrow(() -> new Exception("Manager not found"));
		return manager.getDepartement();
	}

	@Override
	public List<Employee> getManagerEmployees(Long managerId) throws Exception {
		Manager manager = managerRepository.findById(managerId).orElseThrow(() -> new Exception("Manager not found"));
		return manager.getEmployeeManager();
	}

}
