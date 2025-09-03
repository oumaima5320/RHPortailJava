package gestion.rh.arab.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import gestion.rh.arab.entities.Admin;
import gestion.rh.arab.entities.Employee;
import gestion.rh.arab.entities.ImageData;
import gestion.rh.arab.entities.Manager;
import gestion.rh.arab.entities.Rh;
import gestion.rh.arab.repo.AdminRepository;
import gestion.rh.arab.repo.EmployeeRepo;
import gestion.rh.arab.repo.ImageRepository;
import gestion.rh.arab.repo.ManagerRepository;
import gestion.rh.arab.repo.RHRepository;

@Service
public class ImageServiceImpl implements ImageService {
	
	
	@Autowired
	private ImageRepository imageRepository;
	@Autowired
	private EmployeeRepo employeeRepository;
	@Autowired
	private ManagerRepository managerRepository;
	@Autowired
	private AdminRepository adminRepository;
	@Autowired
	private RHRepository rhRepository;

	
	

	@Override
	public byte[] decompressImage(byte[] data) {
		Inflater infater = new Inflater();
		infater.setInput(data);
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream(data.length);
		byte[] tmp = new byte[4 * 1024];
		try {
			while (!infater.finished()) {
				int count = infater.inflate(tmp);
				outputStream.write(tmp, 0, count);
			}
			outputStream.close();
		} catch (Exception ignored) {

		}
		return outputStream.toByteArray();
	}

	@Override
	public byte[] compressImage(byte[] data) {
		Deflater deflater = new Deflater();
		deflater.setLevel(Deflater.BEST_COMPRESSION);
		deflater.setInput(data);
		deflater.finish();

		ByteArrayOutputStream outputStream = new ByteArrayOutputStream(data.length);
		byte[] tmp = new byte[4 * 1024];
		while (!deflater.finished()) {
			int size = deflater.deflate(tmp);
			outputStream.write(tmp, 0, size);
		}
		try {
			outputStream.close();
		} catch (Exception ignored) {

		}
		return outputStream.toByteArray();
	}

	@Override
	public String uploadImage(MultipartFile file) throws IOException {
		ImageData imageData = imageRepository.save(ImageData.builder().name(file.getOriginalFilename())
				.type(file.getContentType()).image(compressImage(file.getBytes())).build());
		if (imageData != null) {
			return "file uploaded successfuly" + file.getOriginalFilename();
		}
		return null;
	}
	public byte[] downloadImage(String fileName) {
		List<ImageData> dbImageData = imageRepository.findByName(fileName);
		byte[] images = decompressImage(dbImageData.get(0).getImage());
		return images;
	}

	@Override
	public void uploadImageEmployee(MultipartFile file, Long employeeId) throws IOException {
		Employee employee = employeeRepository.findById(employeeId).orElse(null);

		// Delete the existing photo from the folder and the database
		ImageData existingImageData = employee.getImageData();
		if (existingImageData != null) {
			employee.setImageData(null); // Remove the existing imageData from the employee
			imageRepository.delete(existingImageData); // Delete the existing imageData from the database
		}

		byte[] imageBytes = file.getBytes();
		ImageData imageData = ImageData.builder()
				.name(file.getOriginalFilename())
				.type(file.getContentType())
				.image(imageBytes)
				.employeePhoto(employee)
				.build();

		employee.setImageData(imageData);
		employeeRepository.save(employee);
		
	}

	@Override
	public void uploadImageManager(MultipartFile file, Long managerId) throws IOException {
		Manager manager = managerRepository.findById(managerId).orElse(null);

		ImageData existingImageData = manager.getImageData();
		if (existingImageData != null) {
			manager.setImageData(null); // Remove the existing imageData from the employee
			imageRepository.delete(existingImageData); // Delete the existing imageData from the database
		}

		byte[] imageBytes = file.getBytes();
		ImageData imageData = ImageData.builder()
				.name(file.getOriginalFilename())
				.type(file.getContentType())
				.image(imageBytes)
				.managerPhoto(manager)
				.build();

		manager.setImageData(imageData);
		managerRepository.save(manager);
		
	}

	@Override
	public void uploadImageAdmin(MultipartFile file, Long adminId) throws IOException {
		Admin admin = adminRepository.findById(adminId).orElse(null);

		ImageData existingImageData = admin.getImageData();
		if (existingImageData != null) {
			admin.setImageData(null); // Remove the existing imageData from the employee
			imageRepository.delete(existingImageData); // Delete the existing imageData from the database
		}

		byte[] imageBytes = file.getBytes();
		ImageData imageData = ImageData.builder()
				.name(file.getOriginalFilename())
				.type(file.getContentType())
				.image(imageBytes)
				.adminphoto(admin)
				.build();

		admin.setImageData(imageData);
		adminRepository.save(admin);
		
	}

	@Override
	public void uploadImageRh(MultipartFile file, Long rhId) throws IOException {
		Rh rh = rhRepository.findById(rhId).orElse(null);

		ImageData existingImageData = rh.getImageData();
		if (existingImageData != null) {
			rh.setImageData(null); // Remove the existing imageData from the employee
			imageRepository.delete(existingImageData); // Delete the existing imageData from the database
		}

		byte[] imageBytes = file.getBytes();
		ImageData imageData = ImageData.builder()
				.name(file.getOriginalFilename())
				.type(file.getContentType())
				.image(imageBytes)
				.rhPhoto(rh)
				.build();

		rh.setImageData(imageData);
		rhRepository.save(rh);
		
	}

}
