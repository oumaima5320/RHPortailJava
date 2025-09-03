package gestion.rh.arab.entities;

import java.util.ArrayList;



import java.util.Collection;
import java.util.Collections;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import com.fasterxml.jackson.annotation.JsonIgnore;

import gestion.rh.arab.entities.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter

@NoArgsConstructor
public class Departement {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long id;
	
	  @Column(unique = true)
    private String codeService;

	private String name;
	
	
	
	
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id", nullable = true)
    private Manager responsableService;
	
	
	
	//rak badalet rh b user kenet Rh rh;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "rh_id")
	@JsonIgnore 
	private User rh;

	
	





	



// c bon

	@OneToMany(mappedBy = "departementEmployee")
	@JsonIgnore
	private Collection<Employee> employees = new ArrayList<>();

	




}
