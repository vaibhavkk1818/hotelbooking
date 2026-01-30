package com.example.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import com.entity.Gallery;
import java.util.List;

public interface GalleryRepository extends JpaRepository<Gallery, Long> {
    List<Gallery> findByCategory(String category); // optional filter by category
}