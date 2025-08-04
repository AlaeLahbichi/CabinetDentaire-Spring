package com.example.CabinetDentaire.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CabinetDentaire.Repository.ReclamationRepository;
import com.example.CabinetDentaire.entities.Reclamation;

@Service
public class ReclamationService  {

    @Autowired
    private ReclamationRepository reclamationRepository ; 

    public void EnregistrerReclamation(Reclamation reclamation)
    {
        this.reclamationRepository.save(reclamation);
    }

    public List<Reclamation> GetAll()
    {
        return this.reclamationRepository.findAll();
    }

    public Optional<Reclamation> findById(int id)
    {
        return this.reclamationRepository.findById(id);
    }
    
}
