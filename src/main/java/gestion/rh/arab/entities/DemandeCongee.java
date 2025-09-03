package gestion.rh.arab.entities;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity

@Table(name="demande_congee")
public class DemandeCongee extends Demande {
	
	
	
	
	
	    @Column(name = "date_fin")
	    private String dateFin;

	    private String descriptionCongee;
	    private String motif;
	    
	    //@Transient
	   // private long congeeDuration;
	    
	    private String seanceDebut;
	    private String seanceFin;
	    
	    @Enumerated(EnumType.STRING)
	    @Column(name = "ReponseRh")
	    private TypeReponse reponseRh;

		
	   
	    //cbon
	    
	   





		@ManyToOne
	    @JoinColumn(name = "employee_id" , nullable = true)
	    private Employee demandeEmployee;
	    
	    
	    
	   
	    
	    //@Column(name = "ReponseRh")
	    //private String 	ReponseRh;
	    
	   
	    
	    @Enumerated(EnumType.STRING)
	    @Column(name = "type_demande_conge")
	    private TypeDemandeCongee typedemandeconge;
	   


		


		

		//public String getReponseRh() {
			//return ReponseRh;
		//}


		//public void setReponseRh(String reponseRh) {
			//ReponseRh = reponseRh;
		//}


		//public String getReponseManager() {
			//return ReponseManager;
		//}


		//public void setReponseManager(String reponseManager) {
			//ReponseManager = reponseManager;
		//}


		

	    // Getters and setters

	  
		
		
		



		

		public TypeDemandeCongee getTypedemandeconge() {
			return typedemandeconge;
		}


		public void setTypedemandeconge(TypeDemandeCongee typedemandeconge) {
			this.typedemandeconge = typedemandeconge;
		}

		
	   

	    public TypeReponse getReponseRh() {
	        return reponseRh;
	    }

	    public void setReponseRh(TypeReponse reponseRh) {
	        this.reponseRh = reponseRh;
	    }


		public DemandeCongee(Long demandeid, String dateFin, User user, long congeeDuration,
				String status, TypeDemandeCongee typedemandeconge, TypeReponse typeReponse, TypeReponse reponseRh,
				TypeReponse reponseManager) {
			super();
			
			
			this.dateFin = dateFin;
			
			
			
			this.typedemandeconge = typedemandeconge;
			
			this.reponseRh = reponseRh;
			
		}


		public Employee getDemandeEmployee() {
			return demandeEmployee;
		}


		public void setDemandeEmployee(Employee demandeEmployee) {
			this.demandeEmployee = demandeEmployee;
		}


		public Long getEmployeeId() {
			// TODO Auto-generated method stub
			return null;
		}





		
		

		
		
	  
	    
	

		
	    
	}


