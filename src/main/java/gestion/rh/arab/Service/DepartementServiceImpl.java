package gestion.rh.arab.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gestion.rh.arab.entities.Departement;
import gestion.rh.arab.entities.Employee;
import gestion.rh.arab.entities.Manager;
import gestion.rh.arab.entities.Rh;
import gestion.rh.arab.repo.DepartementRepo;
import gestion.rh.arab.repo.EmployeeRepo;
import gestion.rh.arab.repo.ManagerRepository;
import gestion.rh.arab.repo.RHRepository;

@Service
public class DepartementServiceImpl implements DepartementService {

	
	@Autowired
	private DepartementRepo servicesRepository;
	@Autowired
	private EmployeeRepo employeeRepository;
	@Autowired
	private ManagerRepository managerRepository;
	@Autowired
	private RHRepository rhRepository;
	
	@Override
	public List<Departement> getAllServices() {
		List<Departement> services = servicesRepository.findAll();
		return services;
	}

	@Override
	public Departement addServices(Departement services) {
		if (servicesRepository.findByName(services.getName()).isPresent()) {
			throw new IllegalArgumentException("Service name already exists");
		}
		if(services.getRh()!=null) {
			Optional<Rh> rh = rhRepository.findById(services.getRh().getId());
			if (!rh.isPresent()) {
				throw new IllegalArgumentException(
						"Error: RH with id " + services.getRh().getId() + " not found!");
			}
		}
		Manager manager = services.getResponsableService();
		if (services.getResponsableService() != null) {
			if (manager.getDepartement() != null) {
				throw new IllegalArgumentException("Manageeeer already has a service");
			}
			manager.setDepartement(services);
			services.setResponsableService(manager);
		}
		return servicesRepository.save(services);
	}

	//  WORK SUCCESS
	@Override
	public Departement updateService(Departement updatedService) {
		Departement existingService = servicesRepository.findById(updatedService.getId()).orElse(null);
		if (existingService == null) {
			throw new IllegalArgumentException("Error: Service not found!");
		}
		existingService.setName(updatedService.getName());

		if(updatedService.getRh() != null) {
			Rh rh = rhRepository.findById(updatedService.getRh().getId()).orElse(null);
				existingService.setRh(rh);
		}

		if (!existingService.getName().equals(updatedService.getName())) {
			if (servicesRepository.findByName(updatedService.getName()).isPresent()) {
				throw new IllegalArgumentException("Service name already exists");
			}
			existingService.setName(updatedService.getName());
		}
		updatedService.setId(existingService.getId());

		Manager newManager = updatedService.getResponsableService();
		Manager oldManager = existingService.getResponsableService();
		if (newManager != null && !newManager.equals(oldManager)) {
			Long managerId = newManager.getId();
			Manager manager = managerRepository.findById(managerId).orElseThrow(() -> new IllegalArgumentException("Error: Manager not found!"));
			if (manager.getDepartement() != null && newManager.getId()!=oldManager.getId()) {
				throw new IllegalArgumentException("Error: Manager already has a service assigned!");
			}

			List<Employee> employeesInService = employeeRepository.findBydepartementEmployee(existingService);
			for (Employee employee : employeesInService) {
				if (employee != null) {
					employee.setResponsableEmployee(newManager);
					employeeRepository.save(employee);
				}
			}

			if (oldManager != null) {
				oldManager.setDepartement(existingService);
			}
			manager.setDepartement(existingService);
			existingService.setResponsableService(manager);
			managerRepository.save(manager);
		}
		return servicesRepository.save(existingService);
	}


	@Override
	public void deleteServicesById(Long id) {
		Optional<Departement> optionalServices = servicesRepository.findById(id);
		if (optionalServices.isPresent()) {
			Departement services = optionalServices.get();
			// remove the association of employees with the service
			  List<Employee> employees = new ArrayList<>(services.getEmployees());
			if (!employees.isEmpty()) {
				employees.forEach(employee -> employee.setDepartementEmployee(null));
				employeeRepository.saveAll(employees);
			}
			// remove the association of the manager with the service
			Manager manager = services.getResponsableService();
			if (manager != null) {
				manager.setDepartement(services);
				managerRepository.save(manager);
			}
			servicesRepository.delete(services);
		}
		
	}

	@Override
	public Departement getServicesById(Long id) {
		Optional<Departement> services = servicesRepository.findById(id);
		return services.isPresent() ? services.get() : null;
	}

	}

	

