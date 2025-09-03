package gestion.rh.arab.entities;

import java.util.ArrayList;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter

public class Rh extends User {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	@OneToMany(mappedBy = "rh", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<Departement> departements = new ArrayList<>();
	
	
	@OneToMany(mappedBy = "demandeRh")
	@JsonIgnore
	private List<Demande> rhsDemande;

	
	@OneToOne(mappedBy = "rhPhoto", cascade = CascadeType.ALL)
	private ImageData imageData;
	
	


	public Rh() {
		
	}

	
	@OneToMany(mappedBy = "rh")
	@JsonIgnore
	private List<Reclamation> reclamations;





	




	public Rh(Long id, String firstname, Integer numeroTelephone, String lastname, String password, String email,
			Integer congeDuration, double congeeBalance, Integer matricule, Integer salaire, String adresse,
			String dateEmbauche, String datenaissance, Departement departement,
			double authorisationBalance, Role role , List<Departement> departements) {
		super(id, firstname, numeroTelephone, lastname, password, email, congeDuration, congeeBalance, matricule, salaire,
				adresse, dateEmbauche, datenaissance, authorisationBalance, role);
		this.departements=departements;
	}




//photo






	public List<Departement> getDepartements() {
		return departements;
	}











	public List<Demande> getRhsDemande() {
		return rhsDemande;
	}
	
	
	

}
