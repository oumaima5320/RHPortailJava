package gestion.rh.arab.Service;

import java.util.List;

import gestion.rh.arab.entities.Departement;
import gestion.rh.arab.entities.Employee;
import gestion.rh.arab.entities.Manager;

public interface ManagerService {

	// ------------------------------------------------------ADMIN--------------------------------------//
	Manager addManager(Manager manager);

	Manager updateManager(Manager manager);

	void deleteManagerById(Long id);
	// ----------------------------------------------------------RH---------------------------------//
		public Manager addManagerToService(Long managerId, Long DepartementId);

		public Manager updateManagerService(Long managerId, Long DepartementId);

		public Manager deleteManagerFromService(Long managerId);

		List<Manager> getAllManagers();

		public Manager getManagerById(Long managerId);

		public Departement getManagerServices(Long managerId) throws Exception;

		public List<Employee> getManagerEmployees(Long managerId) throws Exception;

}
