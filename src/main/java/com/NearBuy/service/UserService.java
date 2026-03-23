package com.NearBuy.service;

import com.NearBuy.dto.SignInDto;
import com.NearBuy.exceptions.InvalidCredentialsException;
import com.NearBuy.exceptions.UserNotFoundException;
import com.NearBuy.enums.UserType;
import com.NearBuy.models.User;
import com.NearBuy.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

//    @Autowired
//    UserRepository userRepository; // Field Based Autowired

    UserRepository userRepository;

    /**
     * Construtor based autowiring
     * @param userRepository
     */
    @Autowired
    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User signin(SignInDto signInDto){
        String email = signInDto.getEmail();
        // We need to get UserRepository and from userRepository we will get User by email
        User user = userRepository.findByEmail(email);
        if(user == null){
            throw new UserNotFoundException(String.format("User with id %s does not exist", email));
        }
        if(user.getPassword().equals(signInDto.getPassword())){
            return user;
        }
        throw new InvalidCredentialsException("Wrong email password entered");
    }

    public User saveOrUpdateUser(User user){
        return userRepository.save(user);
    }

    public boolean isMaintUser(User user){
        return user.getUserType().equals(UserType.MAINT.toString());
    }

    public User getUserById(int id){
        return userRepository.findById(id).orElse(null);
    }


}
