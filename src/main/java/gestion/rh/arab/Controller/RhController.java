package gestion.rh.arab.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gestion.rh.arab.Service.RhService;
import gestion.rh.arab.entities.Rh;

@RequestMapping("/api/rh")
@RestController
@CrossOrigin("*")
public class RhController {
	@Autowired
	private RhService rhService;
	
	@Autowired
	PasswordEncoder encoder;
	
	// WORK SUCCESS
		@PostMapping("/addrh")
		public Object addRh(@RequestBody Rh rh) {
			rh.setPassword(encoder.encode(rh.getPassword()));
			Rh savedrh = rhService.addRhs(rh);
			return ResponseEntity.status(HttpStatus.CREATED).body(savedrh);
		}

		// WORK SUCCESS
		@DeleteMapping("/{id}")
		public void deleteManagerById(@PathVariable Long id) {
			rhService.deleteRhById(id);
		}

		// WORK SUCCESS
		@GetMapping("/{rhId}")
		public Object getServiceById(@PathVariable Long rhId) {
			return rhService.getRhById(rhId);
		}
		
		@GetMapping("/departement/{departementId}")
		public Object getEmployeeService(@PathVariable Long departementId) {
			List<Rh> rhsService = rhService.getAllRhsByDepartementId(departementId);
			return ResponseEntity.status(HttpStatus.CREATED).body(rhsService);
		}
		
		@GetMapping("/all")
		public List<Rh> getAllRH() {
		    return rhService.getAllRhs(); // Assuming you have a method called getAllRH() in your rhService to fetch all RH.
		}



}
