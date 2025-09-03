package gestion.rh.arab.entities;

import java.util.List;

import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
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

public class Employee extends User  {
	
	
	

	//manageridhouaresponsableaalemployee
	
	
	//cbon
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "manager_id")
	@JsonIgnoreProperties({ "employeeManager", "departements" })
	private Manager responsableEmployee;
	
	//
	@OneToMany(mappedBy = "demandeEmployee")
	@JsonIgnore
	private List<Demande> employeesDemande;
	
	@OneToMany(mappedBy = "employee")
	@JsonIgnore
	private List<Reclamation> reclamations;

	
	public List<Demande> getEmployeesDemande() {
		return employeesDemande;
	}

	public void setEmployeesDemande(List<Demande> employeesDemande) {
		this.employeesDemande = employeesDemande;
	}

	//departementidhouadepartementemployee
	//cbon
	
	
	
	
	@ManyToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "departement_id")
	
    private Departement departementEmployee;

	
	
	
	
	
	public Manager getResponsableEmployee() {
		return responsableEmployee;
	}

	public void setResponsableEmployee(Manager responsableEmployee) {
		this.responsableEmployee = responsableEmployee;
	}

	
	
	
	
	//public List<DemandeCongee> getEmployeesDemande() {
		//return employeesDemande;
	//}

	//public void setEmployeesDemande(List<DemandeCongee> employeesDemande) {
		//this.employeesDemande = employeesDemande;
	//}

	
	
	
	public Departement getDepartementEmployee() {
		return departementEmployee;
	}

	public void setDepartementEmployee(Departement departementEmployee) {
		this.departementEmployee = departementEmployee;
	}



	@OneToOne(mappedBy = "employeePhoto", cascade = CascadeType.ALL)
	private ImageData imageData;


	
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	

	

	

	
		
		
		
		
		
		
	
		
		
		
		
		
		
	
		
	
	
		
	
























	
























	























	

































	

	public Employee(Long id, String firstname, Integer numeroTelephone, String lastname, String password, String email,
			Integer congeDuration, double congeeBalance, Integer matricule, Integer salaire, String adresse,
			String dateEmbauche, String datenaissance, Departement departement, double authorisationBalance,
			Role role) {
		super(id, firstname, numeroTelephone, lastname, password, email, congeDuration, congeeBalance, matricule, salaire,
				adresse, dateEmbauche, datenaissance, authorisationBalance, role);
		// TODO Auto-generated constructor stub
	}

	public void setRole(Set<Role> roles) {
		// TODO Auto-generated method stub
		
	}

	public Long getUserId() {
		// TODO Auto-generated method stub
		return null;
	}

	public Employee orElse(Object object) {
		// TODO Auto-generated method stub
		return null;
	}

	

	
	
	
	
	
	
private Integer soldeConge;
    
    // Other existing annotations and relationships
    
    // Add appropriate annotations for the "soldeConge" field
    @Column(name = "solde_conge")
    public Integer getSoldeConge() {
        return soldeConge;
    }

    public void setSoldeConge(Integer soldeConge) {
        this.soldeConge = soldeConge;
    }
	
	
	
	
	
	
	
		
	
	

}
