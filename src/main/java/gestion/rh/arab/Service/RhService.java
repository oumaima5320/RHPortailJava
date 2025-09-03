package gestion.rh.arab.Service;

import java.util.List;

import gestion.rh.arab.entities.Rh;

public interface RhService {
	public List<Rh> getAllRhs();
	Rh addRhs(Rh rh);
	void deleteRhById(Long id);
	Rh getRhById(Long id);
	Rh updateRh(Rh updatedRh);
	List<Rh> getAllRhsByDepartementId(Long departementId);
}
