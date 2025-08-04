package com.example.CabinetDentaire.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CabinetDentaire.entities.Avis;

@Repository
public interface AvisRepository extends JpaRepository<Avis,Integer> {
    
}
