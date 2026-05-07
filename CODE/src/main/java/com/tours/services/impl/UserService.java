package com.tours.services.impl;

import java.util.List;
import java.util.Optional;

import com.tours.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tours.models.User;
import com.tours.repos.UsersRepository;

@Service
public class UserService implements IUserService {

    @Autowired
    UsersRepository usersRepository;


    @Override
    public List<User> getAll(User user) {
        return usersRepository.findAll();
    }

    @Override
    public User findByEmailAndPassword(String email, String password) {
        return usersRepository.findByEmailAndPassword(email,password);
    }

    @Override
    public User getById(Long id) {
        return usersRepository.findById(id).get();
    }

    public User saveUser(User user) {
       return usersRepository.save(user);
    }
    public  void  deleteById(Long id){
        usersRepository.deleteById(id);
    }

}

