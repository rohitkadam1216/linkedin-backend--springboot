package com.personalProject.linkedInProject.userService.service;

import com.personalProject.linkedInProject.userService.dto.UserDTO;
import com.personalProject.linkedInProject.userService.dto.UserLoginDto;
import com.personalProject.linkedInProject.userService.dto.UserSignUpRequestDto;
import com.personalProject.linkedInProject.userService.entity.UserEntity;
import com.personalProject.linkedInProject.userService.exceptions.BadRequestException;
import com.personalProject.linkedInProject.userService.exceptions.PasswordIncorrectException;
import com.personalProject.linkedInProject.userService.exceptions.ResourceNotfoundException;
import com.personalProject.linkedInProject.userService.repository.UserRepository;
import com.personalProject.linkedInProject.userService.utils.PasswordUtils;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {


    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final JwtService jwtService;

    public UserDTO signUp(UserSignUpRequestDto userSignUpRequestDto) {
        UserEntity existingUser = userRepository.findByEmail(userSignUpRequestDto.getEmail());

        if(existingUser != null){
            throw  new BadRequestException("User with email:" + userSignUpRequestDto.getEmail() + "already exist");
        }
        String HashedPass = PasswordUtils.hashPass(userSignUpRequestDto.getPassword());
        userSignUpRequestDto.setPassword(HashedPass);
        UserEntity newUser = modelMapper.map(userSignUpRequestDto , UserEntity.class);
        userRepository.save(newUser);
        return modelMapper.map(newUser , UserDTO.class);
    }

    public String login(UserLoginDto userLoginDto) {

        UserEntity user = userRepository.findByEmail(userLoginDto.getEmail());
        if(user == null){
            throw new ResourceNotfoundException("User with given email: " + userLoginDto.getEmail() + " is not found.");
        }
        boolean verified = PasswordUtils.verifyPassword(userLoginDto.getPassword() , user.getPassword());
        if (!verified){
            throw new PasswordIncorrectException("Password doesn't match the actual password");
        }
        return jwtService.generateAccessToken(user);
    }
}
