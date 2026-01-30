package com.example.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.entity.Gallery;
import java.util.List;

@Service
public class GalleryService {

    @Autowired
    private GalleryRepository galleryRepo;

    public List<Gallery> getAllGallery() {
        return galleryRepo.findAll();
    }

    public List<Gallery> getGalleryByCategory(String category) {
        return galleryRepo.findByCategory(category);
    }
}