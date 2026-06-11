package com.shopping.idreamshoppy.service.image;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.shopping.idreamshoppy.dto.ImageDto;
import com.shopping.idreamshoppy.model.Image;

public interface IImageService {
    Image getImageById(Long id);
    void deleteImageById(Long id);
    List<ImageDto> saveImages(Long productId, List<MultipartFile> files);
    void updateImage(MultipartFile file,  Long imageId);
}
