package gestion.rh.arab.entities;

import javax.persistence.Entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class DemandeFormation extends Demande{
	private String dateFin;
    private String titreFormation;
    private String domaineFormation;
    private String theme;
    private String description;
	
    
    
    

}
