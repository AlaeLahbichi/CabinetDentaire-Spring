package com.example.CabinetDentaire.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CabinetDentaire.Repository.ReservatioRepository;
import com.example.CabinetDentaire.entities.Reservation;

@Service
public class ReservationService {

    @Autowired
    private ReservatioRepository reservatioRepository ;
    

    public Optional<Reservation> get ()
    {
        return this.reservatioRepository.findById(1);
    }

    public List<Reservation> GetAll()
    {
        return this.reservatioRepository.findAll();
    }

    public List<Reservation> GetSpecificDate()
    {
        return this.reservatioRepository.findByLocalDate(LocalDate.parse("2025-08-10"));
    }

    public List<Reservation> findByLocalDate(LocalDate date)
    {
        return this.reservatioRepository.findByLocalDate(date);
    }

    public void EnregistrerReservation(Reservation reservation)
    {
        this.reservatioRepository.save(reservation);
    }

    public Optional<Reservation> findById(Integer id)
    {
        return this.reservatioRepository.findById(id);
    }


}
