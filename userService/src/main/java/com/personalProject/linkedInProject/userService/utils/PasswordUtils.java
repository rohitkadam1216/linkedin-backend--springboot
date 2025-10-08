package com.personalProject.linkedInProject.userService.utils;


import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtils {

    public static String hashPass(String pass){
        return org.mindrot.jbcrypt.BCrypt.hashpw(pass , org.mindrot.jbcrypt.BCrypt.gensalt());
    }

    public static boolean verifyPassword (String passwordText, String passwordHashed){
        return BCrypt.checkpw(passwordText , passwordHashed);
    }
}
