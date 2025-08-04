package com.example.CabinetDentaire.controller;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.CabinetDentaire.DTO.LoginDTO;
import com.example.CabinetDentaire.DTO.RegisterDTO;
import com.example.CabinetDentaire.Service.UserService;
import com.example.CabinetDentaire.entities.User;

@RestController
@RequestMapping(path = "auth")
public class AuthController {

    private final PasswordEncoder passwordEncoder;

    @Autowired
    private UserService userService;

    AuthController(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping(path = "register")
    public ResponseEntity<?> register(@RequestBody RegisterDTO registerDTO )
    {
        String Email = registerDTO.getEmail();
        if(this.userService.findByEmail(Email) == null)
        {
            User user = new User();
            user.setEmail(registerDTO.getEmail());
            user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
            user.setFirstName(registerDTO.getFirstName());
            user.setLastName(registerDTO.getLastName());
            user.setRole(registerDTO.getRole());
            this.userService.EnregistrerUser(user);
            return ResponseEntity.ok(Map.of(
                "message" , "Enregistrement avec succés" , 
                "pass" , true 
            ));
        }else
        {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Cette email existe déjà dans la base de donnée");
        }
    }

    @PostMapping(path = "login")
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO) {
        try {
            User user = userService.findByEmail(loginDTO.getEmail());
            if (user == null) {
                return ResponseEntity.status(HttpStatus.CONFLICT).body("Email non trouvé");
            }
            boolean isMatch = passwordEncoder.matches(loginDTO.getPassword(), user.getPassword());
            if (!isMatch) {
                return ResponseEntity.status(HttpStatus.CONFLICT).body("Mot de passe incorrect");
            }
            Map<String, Object> userMap = new HashMap<>();
            userMap.put("id", user.getId());
            userMap.put("email", user.getEmail());                
            userMap.put("role", user.getRole());
            userMap.put("firstName", user.getFirstName());
            userMap.put("lastName", user.getLastName());
            userMap.put("date_naissance", user.getDateNaissance());
            userMap.put("phone", user.getPhoneNumber());
            userMap.put("adress", user.getAdress());
            userMap.put("status", Boolean.TRUE.equals(user.isStatus()));
            Map<String, Object> response = new HashMap<>();
            response.put("user", userMap);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur serveur");
        }
    }

}
