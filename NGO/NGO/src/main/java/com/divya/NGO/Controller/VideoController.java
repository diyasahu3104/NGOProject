package com.divya.NGO.Controller;

import com.divya.NGO.Entity.Videos;
import com.divya.NGO.Service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/video")
public class VideoController {
    @Autowired
    private VideoService videoService;
    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam("files")MultipartFile files,
                                         @RequestParam("address")String address,
                                         @RequestParam("description")String description)throws IOException {
        try{
            videoService.upload(files,address,description);
            return ResponseEntity.ok("video uploaded successfully");
        }
        catch(Exception e){
            return ResponseEntity.status(500).body("upload failed "+ e.getMessage());
        }
    }
    @GetMapping("getall")
    public ResponseEntity<List<Videos>> getAll(){
        List<Videos> videos = videoService.getAll();
        if(videos.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        else{
            return ResponseEntity.ok(videos);
        }

    }
}
