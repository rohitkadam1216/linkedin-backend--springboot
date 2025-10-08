package com.personalProject.linkedInProject.postService.client;

import com.personalProject.linkedInProject.postService.dto.ConnectionNodeDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient (name = "ConnectionsService" , path = "/api/v1/connection")
public interface ConnectionServiceClient {

    @GetMapping("/{userId}/getFirstDegreeCon")
    List<ConnectionNodeDto> getAllFirstDegConnection (@PathVariable Long userId);

}
