package com.personalProject.linkedInProject.postService.auth;

import feign.RequestInterceptor;
import feign.RequestTemplate;

public class FeignInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate requestTemplate) {
        Long userId = AuthContextHolder.getUserId();
        if (userId != null){
            requestTemplate.header("X-user-id",userId.toString());
        }

    }
}
