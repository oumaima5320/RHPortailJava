package gestion.rh.arab.entities;

import java.util.Optional;

import javax.persistence.Entity;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "reclamation")
public class Reclamation {
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "manager_id")
	    private Manager manager;
	    
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "rh_id")
	    private Rh rh;
	    
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "employee_id")
	 
	    private Employee employee;
	    
	    
	    private String type;
	    
	    private String description;
	     
	   
	   
	    
	    
	    @Enumerated(EnumType.STRING)
	    private TypeReponse typeReponse;
	    
	    @Enumerated(EnumType.STRING)
	    private ReclamationStatus status;

		public void setEmployee(Optional<Employee> employee2) {
			// TODO Auto-generated method stub
			
		}

}
