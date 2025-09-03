package gestion.rh.arab.entities;

import java.util.ArrayList;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Manager extends User{

	

	
	@OneToOne(mappedBy = "managerPhoto", cascade = CascadeType.ALL)
	private ImageData imageData;
	
	
	@OneToMany(mappedBy = "manager")
	@JsonIgnore
	private List<Reclamation> reclamations;



	public Manager(Long id, String firstname, Integer numeroTelephone, String lastname, String password, String email,
			Integer congeDuration, double congeeBalance, Integer matricule, Integer salaire, String adresse,
			String dateEmbauche, String datenaissance, double authorisationBalance,
			Role role, List<Employee> employeeManager, Departement departements) {
		super(id, firstname, numeroTelephone, lastname, password, email, congeDuration, congeeBalance, matricule, salaire,
				adresse, dateEmbauche, datenaissance, authorisationBalance, role);
		this.employeeManager=employeeManager;
		this.departement=departements;
	}


	@OneToMany(mappedBy = "responsableEmployee")
	@JsonIgnore
	private List<Employee> employeeManager = new ArrayList<>();

	public Manager() {
		
		// TODO Auto-generated constructor stub
	}
	
	
	@OneToOne(mappedBy = "responsableService" )
	@JsonIgnoreProperties("responsableService")
	private Departement departement;
	
	
	@OneToMany(mappedBy = "demandeManager")
	@JsonIgnore
	private List<Demande> managersDemande;
	 
	
	
	public void addEmployee(Employee employee) {
		employeeManager.add(employee);
		employee.setResponsableEmployee(this);
	}


	public List<Employee> getEmployeeManager() {
		return employeeManager;
	}


	public void setEmployeeManager(List<Employee> employeeManager) {
		this.employeeManager = employeeManager;
	}


	public Long getUserId() {
		// TODO Auto-generated method stub
		return null;
	}


	public Departement getDepartement() {
		return departement;
	}


	public void setDepartement(Departement departement) {
		this.departement = departement;
	}


	public List<Demande> getManagersDemande() {
		return managersDemande;
	}


	public void setManagersDemande(List<Demande> managersDemande) {
		this.managersDemande = managersDemande;
	}







	
	
	
	
	
	
	
	
	
	

}
