package gestion.rh.arab.entities;

import javax.persistence.Entity;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter

public class DemandeAutorisation extends Demande{
	private double heurSortieAuthorisation;
    private double heurRetourAuthorisation;
    private double minuteSortieAuthorisation;
    private double minuteRetourAuthorisation;
    private String typeAuthorisation;
    private String motif;
    
    @Enumerated(EnumType.STRING)
    private TypeReponse reponseRh;

}
