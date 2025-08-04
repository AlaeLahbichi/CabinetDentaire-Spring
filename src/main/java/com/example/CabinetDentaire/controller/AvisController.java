package com.example.CabinetDentaire.controller;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CabinetDentaire.DTO.AvisDTO;
import com.example.CabinetDentaire.Service.AvisService;
import com.example.CabinetDentaire.Service.UserService;
import com.example.CabinetDentaire.entities.Avis;
import com.example.CabinetDentaire.entities.User;

@RestController
@RequestMapping(path = "avis")
public class AvisController {

    @Autowired
    private AvisService avisService ; 
    @Autowired
    private UserService userService ;

    @PostMapping(path = "enregistrer")
    public ResponseEntity<?> EnregistrementAvis(@RequestBody AvisDTO avisDTO)
    {
        String email = avisDTO.getEmail() ; 
        String texte = avisDTO.getTexte() ;
        String note = avisDTO.getNote() ;

        if(note.isEmpty() || note == null || email.isEmpty() || email == null )
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Une ou plusieurs données sont manquantes");
        }

        User user = this.userService.findByEmail(email);

        if(user == null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Aucun utilisateur ne correspond à votre email ");
        }else
        {
            Avis avis = new Avis();
            avis.setNote(note);
            avis.setTexte(texte);
            avis.setUser(user);
            this.avisService.EnregistrementAvis(avis);
            return ResponseEntity.ok(Map.of(
                "message" , "Enregistrée avec succés" , 
                "ok" , true 
            ));
        }
    }

    @GetMapping(path = "getall")
    public List<Avis> GetAll()
    {
        List<Avis> avisList = this.avisService.GetAll();
        List<Avis> avis = avisList.stream().sorted(Comparator.comparing(Avis::getDateCreation).reversed()).toList();
        return avis ; 
    }
    
}
