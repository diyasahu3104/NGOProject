package com.divya.NGO.Repository;

import com.divya.NGO.Entity.NGO;
import com.divya.NGO.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NGORepository extends JpaRepository<NGO,Long> {

    Optional<NGO> findByEmail(String email);
}
