package com.divya.NGO.Service;

import com.divya.NGO.Entity.NGO;
import com.divya.NGO.Repository.NGORepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class NGOService {
    @Autowired
    private NGORepository ngoRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    public boolean register(NGO ngo) {
        if(ngoRepository.findByEmail(ngo.getEmail()).isPresent()){
            return false;
        }
        else{
            ngo.setEmail(ngo.getEmail().trim());
            ngo.setName(ngo.getName().trim());
            ngo.setPhone(ngo.getPhone());
            ngo.setCategory(ngo.getCategory().trim());
            ngo.setPassword(passwordEncoder.encode(ngo.getPassword()));
            ngoRepository.save(ngo);
            return true;
        }
    }

    public NGO authenticat(String email, String password) {
        Optional<NGO> optionalNGO = ngoRepository.findByEmail(email);
        if(optionalNGO.isPresent()){
            NGO ngo = optionalNGO.get();
            if(passwordEncoder.matches(password,ngo.getPassword())){
                return ngo;
            }
        }
        return null;
    }
}
