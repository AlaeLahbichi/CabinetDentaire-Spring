package com.example.CabinetDentaire.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.CabinetDentaire.DTO.EditDTO;
import com.example.CabinetDentaire.DTO.GetID;
import com.example.CabinetDentaire.DTO.UserDTO;
import com.example.CabinetDentaire.Service.UserService;
import com.example.CabinetDentaire.entities.User;

@RestController
@RequestMapping(path = "user")
public class UserController {

    private final PasswordEncoder passwordEncoder;

    @Autowired
    private UserService userService ;

    UserController(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping(path = "edit")
    public ResponseEntity<?> EditProfile(@RequestBody EditDTO editDTO)
    {
        String email = editDTO.getEmail();
        System.out.println(email);
        User user = this.userService.findByEmail(email);
        if (user == null)
        {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Cet email ne correspond à aucun utilisateur dans la base de donnée");

        }else
        {
            user.setAdress(editDTO.getAdress());
            user.setFirstName(editDTO.getFirstName());
            user.setLastName(editDTO.getLastName());
            user.setAdress(editDTO.getAdress());
            user.setDateNaissance(editDTO.getDate_naissance());
            user.setPhoneNumber(editDTO.getPhone());

            this.userService.EnregistrerUser(user);

            Map<String, Object> response = new HashMap<>();
            response.put("user", Map.of(
                "email", user.getEmail(),
                "role", user.getRole(),
                "firstName", user.getFirstName(),
                "lastName", user.getLastName(),
                "date_naissance" , user.getDateNaissance() ,
                "phone" , user.getPhoneNumber() ,
                "adress" , user.getAdress() ,
                "status" , Boolean.TRUE.equals(user.isStatus())
            ));
            return ResponseEntity.ok(response);
        }
    }

    @PostMapping(path = "delete")
    public ResponseEntity<?> deleteprofil(@RequestBody Map<String , String> ployed )
    {
        String email  = ployed.get("email");
        User user = this.userService.findByEmail(email);

        if(email == null  || email.isEmpty())
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("L'email n'est pas récu une donnée est manquante merci de réssayer encore une fois ");
        }

        if(user == null)
        {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body("Ce email ne correspond à aucun utilisateur dans la base de donnée ");

        }else
        {
            this.userService.delteuser(email);
            ResponseEntity.ok(Map.of(
                "message" , "Suppression avec succés" ,
                "pass" , true 
            ));
        }
        return null;
    }

    @PostMapping(path = "editpassword")
    public ResponseEntity<?> EditPassword(@RequestBody Map<String , String> ployed)
    {
        String email = ployed.get("email");
        String password = ployed.get("password");
        String newPassword = ployed.get("newPassword");

        if (email.isEmpty() || email == null || password.isEmpty() || password == null || newPassword.isEmpty() || newPassword == null )
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Une ou plusieurs données manquantes");
        }

        User user = this.userService.findByEmail(email);

        if(user == null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cet email ne correspond à aucun utilisateur dans la plateforme");
        }else
        {
            boolean is_Match = passwordEncoder.matches(password, user.getPassword());

            if (is_Match)
            {
                user.setPassword(passwordEncoder.encode(newPassword));
                this.userService.EnregistrerUser(user);
                return ResponseEntity.ok(Map.of(
                    "message" , "Modification du password avec succés" , 
                    "pass" , true 
                ));
            }
            else
            {
                return ResponseEntity.status(HttpStatus.CONFLICT).body("Le password saisi est incorrect");
            }
            
        }
    }

    @GetMapping(path = "total")
    public ResponseEntity<?> GetTotalUsers()
    {
        List<User> users = this.userService.GetAll();
        return ResponseEntity.ok(Map.of(
            "message" , "Requête exécutée avec succés" , 
            "ok" , true , 
            "total" , users.size()
        ));
    }

    @GetMapping(path = "getallspecific")
    public ResponseEntity<?> GetAllSpecific()
    {
        List<User> users = userService.GetAll();
        List<UserDTO> usersDTO =  users.stream()
            .map(user -> new UserDTO(user.getId(), user.getEmail() , user.getFirstName() , user.getLastName() , user.getPhoneNumber() , user.getAdress() , user.isStatus() , user.getRole()))
            .collect(Collectors.toList());
        return ResponseEntity.ok(Map.of(
            "message" , "Requête exécutée avec succés" , 
            "ok" , true , 
            "users" , usersDTO
        ));
    }

    @PostMapping(path = "activer")
    public ResponseEntity<?> Activer(@RequestBody GetID getID)
    {
        int id = getID.getId();
        Optional<User> user = this.userService.findById(id);
        if(user.isPresent())
        {
            User personne = user.get();
            personne.setStatus(true);
            this.userService.EnregistrerUser(personne);
            return ResponseEntity.ok(Map.of(
                "message" , "Requête exécutée avec succés" , 
                "ok" , true 
            ));
        }else
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Aucun utilisateur ne correspond à cet id");
        }
    }

}
