package com.passwordmanager.passify.service;

import com.passwordmanager.passify.dto.LoginDetailsDTO;
import com.passwordmanager.passify.entity.LoginDetails;
import com.passwordmanager.passify.repository.LoginDetailRepository;
import org.apache.catalina.mapper.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginDetailsService {

    @Autowired
    LoginDetailRepository loginDetailRepository;

    public LoginDetailsDTO addLoginDetails(LoginDetailsDTO loginDetailsDTO){

        LoginDetails loginDetails = new LoginDetails();
        BeanUtils.copyProperties(loginDetailsDTO,loginDetails);
        var savedLoginDetails = loginDetailRepository.save(loginDetails);
        System.out.println(savedLoginDetails.toString());
        return loginDetailsDTO;
    }
}
