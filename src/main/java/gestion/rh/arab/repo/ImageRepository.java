package gestion.rh.arab.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestion.rh.arab.entities.ImageData;

@Repository
public interface ImageRepository extends JpaRepository<ImageData, Long>{

	List<ImageData> findByName(String name);

	List<ImageData> findAll();
	
}
