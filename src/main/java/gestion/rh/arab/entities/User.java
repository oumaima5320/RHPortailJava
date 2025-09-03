package gestion.rh.arab.entities;




import java.util.ArrayList;



import java.util.Collection;


import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Data
@Builder
@Getter
@Setter
@AllArgsConstructor
@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)

public class User implements UserDetails {
	
	@Id
	@GeneratedValue(strategy= GenerationType.SEQUENCE)

	private Long id;
	private String firstname;
	
	
	
private Integer numeroTelephone;

	private String lastname;
	private String password;
	private String email;
	
	 private Integer congeDuration; 
	private double congeeBalance;
	
	private Integer matricule;
	private Integer salaire;
	private String adresse;
	
	private String dateEmbauche;
	private String datenaissance;
	
	
	//the code service 
	//@ManyToOne
    //@JoinColumn(name = "code_service")
   //private Departement departement;
	
	@JsonProperty("AuthorisationBalance")
	private double authorisationBalance;
	
	
	
	
	
	
	
	
	
	
	
	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	 public User() {
	        // Default constructor with no arguments
	    }


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	

	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}
	
	

	public String getFirstname() {
		return firstname;
	}


	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}


	public String getLastname() {
		return lastname;
	}


	public void setLastname(String lastname) {
		this.lastname = lastname;
	}


	

	@Override
	public boolean isAccountNonExpired() {
		// TODO Auto-generated method stub
		return true ;
	}


	@Override
	public boolean isAccountNonLocked() {
		// TODO Auto-generated method stub
		return true;
	}


	@Override
	public boolean isCredentialsNonExpired() {
		// TODO Auto-generated method stub
		return true;
	}


	@Override
	public boolean isEnabled() {
		// TODO Auto-generated method stub
		return true;
	}


	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return email;
	}
	
	
	@Enumerated(EnumType.STRING)
    private Role role ;


	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
	    List<GrantedAuthority> authorities = new ArrayList<>();
	    if (role != null) {
	    authorities.add(new SimpleGrantedAuthority("ROLE_" + role.toString()));
	    }
	    return authorities;
	}

	

	


	public void setCongeDuration(int totalLeavesTaken) {
		// TODO Auto-generated method stub
		
	}



	public Integer getCongeDuration() {
	    // Return the congé duration value
	    return congeDuration;
	}

	public void setCongeDuration(Integer congeDuration) {
	    this.congeDuration = congeDuration;
	}

	
	
	
	
	
	
	
	
	

	}
	
	
        
	

	
	
	
	
	
	


	
	
	
	
	

