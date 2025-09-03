package gestion.rh.arab.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestion.rh.arab.entities.Evenement;

@Repository
public interface EventRepository extends JpaRepository<Evenement, Long>{

}
