package com.divya.NGO.Controller;

import com.divya.NGO.Entity.Photos;
import com.divya.NGO.Service.PhotoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/image")
public class PhotoController {
    @Autowired
    private PhotoService photoService;
    @PostMapping("/upload")
    public ResponseEntity<String> uploadImage(@RequestParam("file")MultipartFile file,
                                              @RequestParam("address") String address,
                                              @RequestParam("description") String description) throws IOException {
        try{
            photoService.saveImage(file,address,description);
            return ResponseEntity.ok("Image uploaded successfully");
        }
        catch (Exception e){
            return ResponseEntity.status(500).body("Upload failed" + e.getMessage());
        }
    }
    @GetMapping("/allImages")
    public ResponseEntity<List<Photos>> getAllPhotos(){
        List<Photos> photos = photoService.getAllPhotos();
        if(photos.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        else{
            return ResponseEntity.ok(photos);
        }
    }

}
