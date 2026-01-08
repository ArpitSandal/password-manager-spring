package com.passwordmanager.passify.controller;

import com.passwordmanager.passify.dto.LoginDetailsDTO;
import com.passwordmanager.passify.service.LoginDetailsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;

@RestController
@Tag(name="Login details")
public class LoginDetailsController {

    @Autowired
    LoginDetailsService loginDetailsService;

    @PostMapping("/logindetails")
    @Operation(summary= "Add new login details")
    public ResponseEntity<LoginDetailsDTO> addLoginDetails(@RequestBody LoginDetailsDTO loginDetails){
        this.loginDetailsService.addLoginDetails(loginDetails);
        return new ResponseEntity<>(loginDetails, HttpStatus.OK);
    }
}
