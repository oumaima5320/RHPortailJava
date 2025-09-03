package gestion.rh.arab.Service;

import java.io.IOException;
import org.springframework.web.multipart.MultipartFile;


public interface ImageService {
	public byte[] decompressImage(byte[] data);

	public byte[] compressImage(byte[] data);

	public String uploadImage(MultipartFile file) throws IOException;

	public void uploadImageEmployee(MultipartFile file,Long employeeId) throws IOException;

	public void uploadImageManager(MultipartFile file,Long managerId) throws IOException;

	public void uploadImageAdmin(MultipartFile file, Long adminId) throws IOException;

	public void uploadImageRh(MultipartFile file, Long rhId) throws IOException;


}
