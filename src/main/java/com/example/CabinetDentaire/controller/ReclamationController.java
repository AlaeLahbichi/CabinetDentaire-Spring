package com.example.CabinetDentaire.controller;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.CabinetDentaire.DTO.GetID;
import com.example.CabinetDentaire.DTO.ReclamationDTO;
import com.example.CabinetDentaire.Service.ReclamationService;
import com.example.CabinetDentaire.entities.Reclamation;
import com.example.CabinetDentaire.enum1.ReclamationE;

@RestController
@RequestMapping(path = "reclamation")
public class ReclamationController {

    @Autowired
    private ReclamationService reclamationService ;

    @PostMapping("enregistrer")
    public ResponseEntity<?> EnregistrerReclamation(@RequestBody ReclamationDTO reclamationDTO)
    {
        String email = reclamationDTO.getEmail();
        String firstName = reclamationDTO.getFirstName();
        String lastName = reclamationDTO.getLastName();
        String objet = reclamationDTO.getObjet();
        String message = reclamationDTO.getMessage();
        if(email == null || email.isEmpty() || firstName == null || firstName.isEmpty() || lastName == null || lastName.isEmpty() || objet == null || objet.isEmpty() || message == null || message.isEmpty())
        {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Une ou plusieurs données sont manquantes");
        }
        Reclamation reclamation = new Reclamation();
        reclamation.setEmail(email);
        reclamation.setFirstName(firstName);
        reclamation.setLastName(lastName);
        reclamation.setObjet(objet);
        reclamation.setMessage(message);
        reclamation.setStatus(ReclamationE.Pending);
        this.reclamationService.EnregistrerReclamation(reclamation);
        return ResponseEntity.ok(Map.of(
                "message" , "Requête exécutée avec succés" , 
                "ok" , true 
        ));
    }

    @GetMapping(path = "getall")
    public ResponseEntity<?> GetAll()
    {
        List<Reclamation> sortedReclamations = this.reclamationService.GetAll()
        .stream()
        .sorted(Comparator.comparing(Reclamation::getDateCreation).reversed())
        .toList();
        return ResponseEntity.ok(Map.of(
            "message" , "Requête exécutée avec succés" , 
            "ok" , true , 
            "reclamations" , sortedReclamations
        ));
    }

    @PostMapping(path = "canceled")
    public ResponseEntity<?> Canceled(@RequestBody GetID getID )
    {
        int id = getID.getId();
        Optional<Reclamation> recOptional = this.reclamationService.findById(id);
        if (recOptional.isPresent())
        {
            Reclamation reclamation = recOptional.get();
            reclamation.setStatus(ReclamationE.Canceled);
            this.reclamationService.EnregistrerReclamation(reclamation);
            return ResponseEntity.ok(Map.of(
                "message" , "Requête exécutée avec succés" , 
                "ok" , true 
            ));
        }else
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Aucune réclmation ne correspond à ce id dans la base de donné");
        }
    }

    @PostMapping(path = "resolved")
    public ResponseEntity<?> Resolved(@RequestBody GetID getID )
    {
        int id = getID.getId();
        Optional<Reclamation> recOptional = this.reclamationService.findById(id);
        if (recOptional.isPresent())
        {
            Reclamation reclamation = recOptional.get();
            reclamation.setStatus(ReclamationE.Resolved);
            this.reclamationService.EnregistrerReclamation(reclamation);
            return ResponseEntity.ok(Map.of(
                "message" , "Requête exécutée avec succés" , 
                "ok" , true 
            ));
        }else
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Aucune réclmation ne correspond à ce id dans la base de donné");
        } 
    }

    @PostMapping(path = "get")
    public ResponseEntity<?> Get (@RequestBody GetID getID)
    {
        int id = getID.getId();
        Optional<Reclamation> recOptional = this.reclamationService.findById(id);
        if (recOptional.isPresent())
        {
            return ResponseEntity.ok(Map.of(
                "message" , "Requête exécutée avec succés" , 
                "ok" , true ,
                "reclamation" ,  recOptional.get()
            ));
        }else
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Aucune réclmation ne correspond à ce id dans la base de donné");
        } 

    }

    

}
