package com.divya.NGO.Service;

import com.divya.NGO.Entity.Photos;
import com.divya.NGO.Repository.PhotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PhotoService {
    @Autowired
    private PhotoRepository photoRepository;

    public Photos saveImage(MultipartFile file, String address, String description) throws IOException {
        Photos photos = new Photos();
        photos.setFileName(file.getOriginalFilename());
        photos.setImage(file.getBytes());
        photos.setAddress(address);
        photos.setDescription(description);
        photos.setDate(LocalDateTime.now());

        return photoRepository.save(photos);

    }

    public List<Photos> getAllPhotos() {
        return photoRepository.findAll();
    }
}
