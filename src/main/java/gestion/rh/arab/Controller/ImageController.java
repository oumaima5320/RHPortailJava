package gestion.rh.arab.Controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import gestion.rh.arab.Service.ImageService;
import gestion.rh.arab.Service.ImageServiceImpl;
import gestion.rh.arab.entities.ImageData;
import gestion.rh.arab.repo.ImageRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

@CrossOrigin("*")
@RequestMapping("/api/image")
@RestController
public class ImageController {
	@Autowired
	private ImageServiceImpl imageServiceImpl;
	@Autowired
	private ImageService imageService;
	@Autowired
	private ImageRepository imageRepository;

	@PostMapping
	public String uploadImage(@RequestParam("file") MultipartFile file) throws IOException {
		return imageService.uploadImage(file);
	}

	@GetMapping("/{fileName}")
	public ResponseEntity<?> downloadImage(@PathVariable String fileName){
		byte[] imageData = imageServiceImpl.downloadImage(fileName);
		return ResponseEntity.status(HttpStatus.OK)
				.contentType(MediaType.valueOf("image/png"))
				.body(imageData);
	}
	@GetMapping("/all")
	public ResponseEntity<List<ImageData>> getAllImages() {
	    List<ImageData> images = imageRepository.findAll();
	    return ResponseEntity.status(HttpStatus.OK).body(images);
	}

	@PostMapping("/employee/{employeeId}")
	public ResponseEntity<?> uploadImageEmployee(@PathVariable Long employeeId, @RequestParam("file") MultipartFile file) throws IOException {
		try {
		 imageService.uploadImageEmployee(file, employeeId);
			return ResponseEntity.ok().build();
		} catch (IOException e) {
			// Handle the exception appropriately
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	@PostMapping("/admin/{adminId}")
	public ResponseEntity<?> uploadImageAdmin(@PathVariable Long adminId, @RequestParam("file") MultipartFile file) throws IOException {
		try {
			imageService.uploadImageAdmin(file, adminId);
			return ResponseEntity.ok().build();
		} catch (IOException e) {
			// Handle the exception appropriately
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	@PostMapping("/manager/{managerId}")
	public ResponseEntity<?> uploadImageManager(@PathVariable Long managerId, @RequestParam("file") MultipartFile file) throws IOException {
		try {
			imageService.uploadImageManager(file, managerId);
			return ResponseEntity.ok().build();
		} catch (IOException e) {
			// Handle the exception appropriately
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	@PostMapping("/rh/{rhId}")
	public ResponseEntity<?> uploadImageRh(@PathVariable Long rhId, @RequestParam("file") MultipartFile file) throws IOException {
		try {
			imageService.uploadImageRh(file, rhId);
			return ResponseEntity.ok().build();
		} catch (IOException e) {
			// Handle the exception appropriately
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

}
