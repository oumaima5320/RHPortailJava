package gestion.rh.arab.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestion.rh.arab.entities.Departement;
import gestion.rh.arab.entities.Employee;
import gestion.rh.arab.entities.Manager;


@Repository

public interface EmployeeRepo extends JpaRepository<Employee, Integer>{

	List<Employee> findBydepartementEmployee(Departement epartementEmployee);
	
List<Employee> findByResponsableEmployee(Manager responsableEmployee);
	
	boolean existsByMatricule(int matricule);


	List<Employee> findEmployeesBydepartementEmployee(Departement departement);

	
	//tanssech hthy
	//Optional<Departement> findById(Long id);
	 Optional<Employee> findById(long employeeId);

	void deleteById(Long id);

	
}
