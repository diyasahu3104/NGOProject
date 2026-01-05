package com.divya.NGO.Service;

import com.divya.NGO.Entity.Videos;
import com.divya.NGO.Repository.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class VideoService {
    @Autowired
    private VideoRepository videoRepository;
    public Videos upload(MultipartFile files, String address, String description) throws IOException {
        Videos videos = new Videos();
        videos.setVideoName(files.getOriginalFilename());
        videos.setVideo(files.getBytes());
        videos.setAddress(address);
        videos.setDescription(description);
        videos.setDate(LocalDateTime.now());
        return videoRepository.save(videos);

    }

    public List<Videos> getAll() {
        return videoRepository.findAll();
    }
}
