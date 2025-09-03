package gestion.rh.arab.entities;

import java.time.LocalDate;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@Table(name = "demande")
public class Demande {
	
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    
	private Long idDemande;
	
	@JsonFormat(pattern = "yyyy-MM-dd")
	private Date dateDemande;

    private String dateDebut;
    @Enumerated(EnumType.STRING)
    private TypeReponse reponseManager;
    private String annee;
    private String dateFin;
    
    
    
    @ManyToOne
    @JoinColumn(name = "employee_id" , nullable = true)
    private Employee demandeEmployee;
    
    @ManyToOne
    @JoinColumn(name = "manager_id" , nullable = true)
    private Manager demandeManager;
    
    @ManyToOne
    @JoinColumn(name = "rh_id" , nullable = true)
    private Rh demandeRh;

	public Long getIdDemande() {
		return idDemande;
	}

	public void setIdDemande(Long idDemande) {
		this.idDemande = idDemande;
	}

	
	


	public String getDateDebut() {
		return dateDebut;
	}

	public void setDateDebut(String dateDebut) {
		this.dateDebut = dateDebut;
	}

	public TypeReponse getReponseManager() {
		return reponseManager;
	}

	public void setReponseManager(TypeReponse reponseManager) {
		this.reponseManager = reponseManager;
	}

	public String getAnnee() {
		return annee;
	}

	public void setAnnee(String annee) {
		this.annee = annee;
	}

	public Employee getDemandeEmployee() {
		return demandeEmployee;
	}

	public void setDemandeEmployee(Employee demandeEmployee) {
		this.demandeEmployee = demandeEmployee;
	}

	public Manager getDemandeManager() {
		return demandeManager;
	}

	public void setDemandeManager(Manager demandeManager) {
		this.demandeManager = demandeManager;
	}

	public Rh getDemandeRh() {
		return demandeRh;
	}

	public void setDemandeRh(Rh demandeRh) {
		this.demandeRh = demandeRh;
	}

	public String getDateFin() {
		return dateFin;
	}

	public void setDateFin(String dateFin) {
		this.dateFin = dateFin;
	}
    
    
    


}
