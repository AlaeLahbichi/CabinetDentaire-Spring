package com.example.CabinetDentaire.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CabinetDentaire.Repository.UserRepository;
import com.example.CabinetDentaire.entities.User;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository ;
    

    public void EnregistrerUser(User user)
    {
        this.userRepository.save(user);
    }

    public User findByEmail(String email)
    {
        return this.userRepository.findByEmail(email);
    }

    public List<User> GetAll()
    {
        return this.userRepository.findAll();
    }

    public void delteuser(String email)
    {
        User user = this.userRepository.findByEmail(email);
        this.userRepository.delete(user);
    }

    public Optional<User> findById(int id)
    {
        return this.userRepository.findById(id);
    }

}
