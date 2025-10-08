package com.personalProject.linkedInProject.userService.controller;

import com.personalProject.linkedInProject.userService.dto.UserDTO;
import com.personalProject.linkedInProject.userService.dto.UserLoginDto;
import com.personalProject.linkedInProject.userService.dto.UserSignUpRequestDto;
import com.personalProject.linkedInProject.userService.service.UserService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class UserController {

    private final UserService userService;

    @PostMapping("/signUp")
    public ResponseEntity<UserDTO> signUp (@RequestBody UserSignUpRequestDto userSignUpRequestDto) throws BadRequestException {
        UserDTO newUser = userService.signUp(userSignUpRequestDto);
        return new ResponseEntity<>(newUser , HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login (@RequestBody UserLoginDto userLoginDto) {
        String jwtToken = userService.login(userLoginDto);
        return new ResponseEntity<>(jwtToken, HttpStatus.OK);
    }



}
