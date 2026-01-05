package com.divya.NGO.Controller;

import com.divya.NGO.Entity.NGO;
import com.divya.NGO.Service.NGOService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/ngos")
public class NGOController {

    @Autowired
    private NGOService ngoService;
    @PostMapping("/register")

    public ResponseEntity<String> register(@RequestBody NGO ngo){
        boolean ngoregister = ngoService.register(ngo);
        if(ngoregister){
            return ResponseEntity.ok("Registration Successful");
        }
        else{
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User exist");
        }
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String ,String> data , HttpSession session){
        NGO ngo = ngoService.authenticat(data.get("email"),data.get("password"));
        if(ngo!=null){
            session.setAttribute("ngo",ngo);
            return ResponseEntity.ok(Map.of("message","login successful",
                    "name",ngo.getName()));
        }
        else{
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid credentials"));
        }
    }
}
