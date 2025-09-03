package gestion.rh.arab.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gestion.rh.arab.Service.AdminService;
import gestion.rh.arab.entities.Admin;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/admin")

public class adminController {
	 @Autowired
	    private AdminService adminService;
	    @Autowired
	    PasswordEncoder encoder;
	    
	    @PostMapping("/addadmin")
	    public Admin addAdmin(@RequestBody Admin admin) {

	        admin.setPassword(encoder.encode(admin.getPassword()));

	        return adminService.addAdmin(admin);
	    }

	    @PutMapping("/{id}")
	    public Admin updateAdmin( @RequestBody Admin admin) {
	        return adminService.updateAdmin(admin);
	    }

	    @DeleteMapping("/{id}")
	    public void deleteAdmin(@PathVariable Long id) {
	        adminService.deleteAdminById(id);
	    }

	    @GetMapping("")
	    public List<Admin> getAllAdmins() {
	        return adminService.getAllAdmins();
	    }

	    @GetMapping("/{id}")
	    public Admin getAdminById(@PathVariable Long id) {
	        return adminService.getAdminById(id);
	    }

}
