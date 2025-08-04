package com.example.CabinetDentaire.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.CabinetDentaire.DTO.GetID;
import com.example.CabinetDentaire.DTO.ReservatioDTO;
import com.example.CabinetDentaire.Service.ReservationService;
import com.example.CabinetDentaire.Service.UserService;
import com.example.CabinetDentaire.entities.Reservation;
import com.example.CabinetDentaire.entities.User;
import com.example.CabinetDentaire.enum1.ReservationE;

@RestController
@RequestMapping(path = "reservation")
public class ReservationController {

    @Autowired
    private ReservationService reservationService ;

    @Autowired
    private UserService userService ;  

    @GetMapping(path = "test")
    public List<String> getHour()
    {

        List<String> time = new ArrayList<>() ;
        for(Reservation r : this.reservationService.GetSpecificDate())
        {
            LocalTime t = r.getLocalTime();
            time.add(t.format(DateTimeFormatter.ofPattern("HH:mm")));
        }

        return time ; 
        
    }

    @GetMapping("/verify")
    public List<String> verify(@RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
    List<Reservation> reservations = this.reservationService.findByLocalDate(date);
        return reservations.stream()
            .map(r -> r.getLocalTime().format(DateTimeFormatter.ofPattern("HH:mm")))
            .toList();
    }

    @PostMapping("enregistrer")
    public ResponseEntity<?> EnregistrerReservation(@RequestBody ReservatioDTO reservatioDTO){
        String email = reservatioDTO.getPatientEmail();
        String name = reservatioDTO.getPatientName();
        String phone = reservatioDTO.getPatientPhone();
        int user_id = reservatioDTO.getUser_id();
        String visiteType = reservatioDTO.getVisitType();
        String description = reservatioDTO.getConsultationReason();
        LocalDate date = reservatioDTO.getAppointmentDate();
        String time = reservatioDTO.getAppointmentTime();

        if (email == null || email.isEmpty() || name == null || name.isEmpty() || phone == null || phone.isEmpty() || visiteType.isEmpty() || visiteType == null || date == null || time.isEmpty() || time == null )
        {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Une ou plusieurs données manquantes merci de bien remplir les champs obligatoires");
        }else
        {
            Optional<User> user = this.userService.findById(user_id);
            if(user.isPresent())
            {
                if(user.get().isStatus())
                {
                    Reservation reservation = new Reservation();
                    reservation.setLocalDate(date);
                    reservation.setLocalTime(LocalTime.parse(time));
                    reservation.setTypeVisite(visiteType);
                    reservation.setDescription(description);
                    reservation.setUser(user.get());
                    reservation.setStatus(ReservationE.pending);
                    this.reservationService.EnregistrerReservation(reservation);
                    return ResponseEntity.ok(Map.of(
                        "message" , "Enregistrement de la réservation avec succés" , 
                        "ok" , true
                    ));
                }
                else 
                {
                        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Votre compte est inactif merci d'attendre qu'il soit actif par l'un de nos admin");
                }
            }else
            {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Votre compte est introuvable merci de saisir les bons informations");
            }
        }

}

    @GetMapping("getall")
    public ResponseEntity<?> GetAll_Reservation() {
        List<Reservation> allReservations = this.reservationService.GetAll();
        LocalDate now = LocalDate.now(); 
        List<Reservation> futureReservations = allReservations.stream()
            .filter(res -> res.getLocalDate().isAfter(now))
            .filter(res -> {
                ReservationE status = res.getStatus();
                return status == ReservationE.pending || status == ReservationE.reserved ; 
            })
            .sorted(Comparator.comparing(Reservation::getLocalDate))
            .toList();
        return ResponseEntity.ok(Map.of(
            "message", "Requête passée avec succès",
            "ok", true,
            "reservations", futureReservations
        ));
    }

    @PostMapping("getspecific")
    public ResponseEntity<?> GetSpecific_Reservation(@RequestBody GetID getID ) {
        int id = getID.getId();
        List<Reservation> allReservations = this.reservationService.GetAll();
        LocalDate now = LocalDate.now(); 
        List<Reservation> futureReservations = allReservations.stream()
            .filter(res -> res.getLocalDate().isAfter(now))
            .filter(res -> res.getUser() != null && res.getUser().getId() == id)
            .filter(res -> {
                ReservationE status = res.getStatus();
                return status == ReservationE.pending || status == ReservationE.reserved ; 
            })
            .sorted(Comparator.comparing(Reservation::getLocalDate))
            .toList();
        return ResponseEntity.ok(Map.of(
            "message", "Requête passée avec succès",
            "ok", true,
            "reservations", futureReservations
        ));
    }

    @PostMapping("cancel")
    public ResponseEntity<?> Cancel_Reservation(@RequestBody Map<String,Object> body)
    {
        Integer id = Integer.valueOf(body.get("id").toString());
        if(id == null)
        {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Une erreur s'est produite merci de réssayer encore une fois");
        }
        Optional<Reservation> reservationOptional = this.reservationService.findById(id);
        if(reservationOptional.isPresent())
        {
            Reservation reservation = reservationOptional.get();
            reservation.setStatus(ReservationE.canceled);
            this.reservationService.EnregistrerReservation(reservation);
            return ResponseEntity.ok(Map.of(
                "message" , "La réservation a été annulée avec succés" , 
                "ok" , true 
            ));
        }else
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("La réservation est introuvable dans la base de donnée") ;
        }
    }

    @PostMapping("confirmer")
    public ResponseEntity<?> Confirmer_Reservation(@RequestBody Map<String,Object> body)
    {
        Integer id = Integer.valueOf(body.get("id").toString());
        if(id == null)
        {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Une erreur s'est produite merci de réssayer encore une fois");
        }
        Optional<Reservation> reservationOptional = this.reservationService.findById(id);
        if(reservationOptional.isPresent())
        {
            Reservation reservation = reservationOptional.get();
            reservation.setStatus(ReservationE.reserved);
            this.reservationService.EnregistrerReservation(reservation);
            return ResponseEntity.ok(Map.of(
                "message" , "La réservation a été confirmée avec succés" , 
                "ok" , true 
            ));
        }else
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("La réservation est introuvable dans la base de donnée") ;
        }
    }

    @PostMapping("finaliser")
    public ResponseEntity<?> Finaliser_Reservation (@RequestBody Map<String,Object> body)
    {
        Integer id = Integer.valueOf(body.get("id").toString());
        if(id == null)
        {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Une erreur s'est produite merci de réssayer encore une fois");
        }
        Optional<Reservation> reservationOptional = this.reservationService.findById(id);
        if(reservationOptional.isPresent())
        {
            Reservation reservation = reservationOptional.get();
            reservation.setStatus(ReservationE.passed);
            this.reservationService.EnregistrerReservation(reservation);
            return ResponseEntity.ok(Map.of(
                "message" , "La réservation a été finalisée avec succés" , 
                "ok" , true 
            ));
        }else
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("La réservation est introuvable dans la base de donnée") ;
        }
    }

    @GetMapping("archive")
    public ResponseEntity<?> Reservation_Archive()
    {
        List<Reservation> reservations = this.reservationService.GetAll();
        List<Reservation> archivedReservations = reservations.stream()
            .filter(res -> {
                ReservationE status = res.getStatus();
                return status == ReservationE.canceled || status == ReservationE.passed ; 
            })
            .sorted(Comparator.comparing(Reservation::getLocalDate))
            .toList();
        return ResponseEntity.ok(archivedReservations);
    }

    @PostMapping("historique")
    public ResponseEntity<?> Historique_Archive(@RequestBody GetID getID)
    {
        int id = getID.getId();
        List<Reservation> reservations = this.reservationService.GetAll();
        List<Reservation> archivedReservations = reservations.stream()
            .filter(res -> res.getUser() != null && res.getUser().getId() == id)
            .filter(res -> {
                ReservationE status = res.getStatus();
                return status == ReservationE.canceled || status == ReservationE.passed ; 
            })
            .sorted(Comparator.comparing(Reservation::getLocalDate))
            .toList();
        return ResponseEntity.ok(archivedReservations);
    }

}
