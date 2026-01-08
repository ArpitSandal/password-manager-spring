package com.passwordmanager.passify.dto;

import com.passwordmanager.passify.entity.LoginDetails;
import lombok.Data;

@Data
public class LoginDetailsDTO {
    String name;
    String username;

    String password;

    String url;
}
