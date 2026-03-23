package com.NearBuy.service;

import com.NearBuy.models.RegistrationRequest;
import com.NearBuy.repositories.RegistrationRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistrationRequestService {

    @Autowired
    RegistrationRequestRepository registrationRequestRepository;

    public RegistrationRequest saveOrUpdate(RegistrationRequest registrationRequest){
        return registrationRequestRepository.save(registrationRequest);
    }
}
