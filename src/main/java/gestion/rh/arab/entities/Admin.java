package gestion.rh.arab.entities;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.OneToOne;

import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter

public class Admin  extends User {

	public Admin() {
		
		
		
		super();
		// TODO Auto-generated constructor stub
	}

	public Admin(Long id, String firstname, Integer numeroTelephone, String lastname, String password, String email,
			Integer congeDuration, double congeeBalance, Integer matricule, Integer salaire, String adresse,
			String dateEmbauche, String datenaissance, Departement departement, double authorisationBalance,
			Role role) {
		super(id, firstname, numeroTelephone, lastname, password, email, congeDuration, congeeBalance, matricule, salaire,
				adresse, dateEmbauche, datenaissance, authorisationBalance, role);
		// TODO Auto-generated constructor stub
	}

	
	
	
	@OneToOne(mappedBy = "adminphoto", cascade = CascadeType.ALL)
    private ImageData imageData;
	
	

	

	
	
	
	
	}

	
	
	
	
	


