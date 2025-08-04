package com.example.CabinetDentaire.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CabinetDentaire.entities.Reclamation;

@Repository
public interface ReclamationRepository extends JpaRepository<Reclamation,Integer> {

}
