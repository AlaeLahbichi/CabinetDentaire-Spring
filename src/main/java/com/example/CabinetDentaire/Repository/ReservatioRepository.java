package com.example.CabinetDentaire.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CabinetDentaire.entities.Reservation;
import java.util.List;
import java.time.LocalDate;


@Repository
public interface ReservatioRepository extends JpaRepository<Reservation,Integer> {

    List<Reservation> findByLocalDate(LocalDate localDate);
    
}
