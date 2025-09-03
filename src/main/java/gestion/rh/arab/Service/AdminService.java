package gestion.rh.arab.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import gestion.rh.arab.entities.Admin;


public interface AdminService {
	 Admin addAdmin(Admin admin);
	    Admin updateAdmin(Admin admin);
	    void deleteAdminById(Long id);
	    List<Admin> getAllAdmins();
	    Admin getAdminById(Long id);
}
