package gestion.rh.arab.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestion.rh.arab.entities.Demande;
import gestion.rh.arab.entities.TypeReponse;

@Repository
public interface DemandeRepository extends JpaRepository<Demande, Long>{
	
	List<Demande> findByReponseManager(TypeReponse reponseManager);
	    List<Demande> findByReponseManagerAndDemandeManagerId(TypeReponse reponseManager, Long managerId);
}
