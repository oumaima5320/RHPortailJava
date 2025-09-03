package gestion.rh.arab.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestion.rh.arab.entities.Departement;
import gestion.rh.arab.entities.Rh;

@Repository
public interface RHRepository extends JpaRepository<Rh, Long> {
	List<Rh> findByDepartements (Departement departementEmployee);
}
