package gestion.rh.arab.Service;

import java.util.List;
import java.util.Optional;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gestion.rh.arab.entities.Departement;
import gestion.rh.arab.entities.Rh;
import gestion.rh.arab.repo.DepartementRepo;
import gestion.rh.arab.repo.RHRepository;
import gestion.rh.arab.repo.UserRepo;

@Service

public class RhServiceImpl implements RhService{

	@Autowired
	private RHRepository rhRepository;

	@Autowired
	private UserRepo userRepository;
	
	
	@Autowired
	private DepartementRepo departementRepository;
	
	@Override
	public List<Rh> getAllRhs() {
		
		return rhRepository.findAll();
	}

	@Override
	public Rh addRhs(Rh rh) {
		if (userRepository.existsByEmail(rh.getEmail())) {
			throw new IllegalArgumentException("Error: Email is already taken!");
		}
		if(userRepository.existsByMatricule(rh.getMatricule())){
			throw new IllegalArgumentException("Error: Matricule is already taken!");
		}

		
		

		return rhRepository.save(rh);
	}

	@Override
	public void deleteRhById(Long id) {
	   
	}
		
	

	@Override
	public Rh getRhById(Long id) {
		Optional<Rh> rh = rhRepository.findById(id);
		return rh.isPresent()?rh.get():null;
	}

	@Override
	public Rh updateRh(Rh updatedRh) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Rh> getAllRhsByDepartementId(Long departementId) {
		Departement departement = departementRepository.findById(departementId).orElse(null);
		return rhRepository.findByDepartements(departement);
	}

}
