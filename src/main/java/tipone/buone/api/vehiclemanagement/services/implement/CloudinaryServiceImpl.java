package tipone.buone.api.vehiclemanagement.services.implement;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import tipone.buone.api.vehiclemanagement.services.CloudinaryService;

import java.io.IOException;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CloudinaryServiceImpl implements CloudinaryService {

    private final Cloudinary cloudinary;

    @Override
    public void deleteImage(String imageId) throws IOException {
        cloudinary.uploader().destroy(imageId, ObjectUtils.emptyMap());
    }

    @Override
    public String uploadFile(MultipartFile file) throws IOException {
        Map<?,?> imagePath = cloudinary.uploader().upload(file.getBytes(),ObjectUtils.emptyMap());
        return imagePath.get("url").toString();
    }
}
