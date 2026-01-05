package com.divya.NGO.Repository;

import com.divya.NGO.Entity.Photos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhotoRepository extends JpaRepository<Photos,Long> {
}
