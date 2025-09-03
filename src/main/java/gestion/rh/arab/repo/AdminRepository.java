package gestion.rh.arab.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestion.rh.arab.entities.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {

}
