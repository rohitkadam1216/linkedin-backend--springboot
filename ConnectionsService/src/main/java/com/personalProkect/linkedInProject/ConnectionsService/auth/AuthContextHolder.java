package com.personalProkect.linkedInProject.ConnectionsService.auth;

public class AuthContextHolder {

    private static final ThreadLocal<Long> currentUserId = new ThreadLocal<>();

    public static long getUserId(){
        return currentUserId.get();
    }

    static void setUserId(Long userId){
        currentUserId.set(userId);
    }

    static void clear(){
        currentUserId.remove();
    }
}
