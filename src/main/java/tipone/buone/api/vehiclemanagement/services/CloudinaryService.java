package tipone.buone.api.vehiclemanagement.services;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface CloudinaryService {
    void deleteFile(String imageId) throws IOException;
    String uploadFile(MultipartFile file) throws IOException;
}
