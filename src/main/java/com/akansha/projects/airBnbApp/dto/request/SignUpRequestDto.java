package com.akansha.projects.airBnbApp.dto.request;

import lombok.Data;

@Data
public class SignUpRequestDto {

    private String email;
    private String password;
    private String name;
}
