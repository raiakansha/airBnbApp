package com.akansha.projects.airBnbApp.dto;

import com.akansha.projects.airBnbApp.entity.User;
import com.akansha.projects.airBnbApp.enums.Gender;
import lombok.Data;
@Data
public class GuestDto {
    private Long id;
    private User user;
    private String name;
    private Gender gender;
    private Integer age;
}
