package com.example.CabinetDentaire.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CabinetDentaire.Repository.AvisRepository;
import com.example.CabinetDentaire.entities.Avis;

@Service
public class AvisService {

    @Autowired
    private AvisRepository avisRepository;

    public void EnregistrementAvis(Avis avis)
    {
        this.avisRepository.save(avis);
    }
    
    public List<Avis> GetAll()
    {
        return this.avisRepository.findAll();
    }

}
