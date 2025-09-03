package gestion.rh.arab.Service;

import java.util.List;

import gestion.rh.arab.entities.Employee;

public interface EmployeService {
	
	
	// ----------------------------------------------ADMIN--------------------------------------------------------//
		Employee addEmployee(Employee employee);//

		void deleteEmployeeById(Long id);//

		Employee updateEmployee(Employee employee);//
	

		
		// ----------------------------------------------RH----------------------------------------------------------//
		Employee getEmployeeById(Long id);//
////nzid employee lel manager ay haja aandha aaleka b manager w employee "RH"
		void addEmployeeToManager(Long employeeId, Long managerId); //

		void updateEmployeeManager(Long employeeId, Long newManagerId); //

		void deleteEmployeeManager(Long employeeId); ///

		List<Employee> getAllEmployees();//

		// ALSO MANAGER
		List<Employee> getAllEmployeesByManager(Long managerId); //

		List<Employee> getAllEmployeesByEmployee(Long employeeId); //
		
		
		
		// ALSO MANAGER
		Employee getEmployeeByManagerId(Long managerId, Long employeeId);//

		void addEmployeeToDepartement(Long employeeId, Long DepartementId);//

		void updateEmployeeDepartement(Long employeeId, Long DepartementId);//

		void deleteEmployeeDepartement(Long employeeId); //

		Employee getEmployeeByDepartementId(Long DepartementId, Long employeeId);//

		List<Employee> getAllEmployeesByDepartementId(Long DepartementId);//

		
		
		
		/////
		
		void deleteEmployeeById(Integer id);

		void updatePassword(Employee employee);


		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
}
