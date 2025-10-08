package com.personalProject.linkedInProject.userService.dto;

import lombok.Data;

@Data
public class UserSignUpRequestDto {
    private String name;
    private String email;
    private String password;
}
