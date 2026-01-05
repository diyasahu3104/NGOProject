package com.divya.NGO.Repository;

import com.divya.NGO.Entity.Videos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VideoRepository extends JpaRepository<Videos,Long> {
}
