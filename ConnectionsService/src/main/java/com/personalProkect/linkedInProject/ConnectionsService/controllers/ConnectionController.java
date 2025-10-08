package com.personalProkect.linkedInProject.ConnectionsService.controllers;

import com.personalProkect.linkedInProject.ConnectionsService.enitity.ConnectionNode;
import com.personalProkect.linkedInProject.ConnectionsService.services.ConnectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ConnectionController {

    private final ConnectionService connectionService;

    @GetMapping("/{userId}/getFirstDegreeCon")
    public ResponseEntity<List<ConnectionNode>> getAllFirstDegConnection (@PathVariable Long userId){
        List<ConnectionNode> firstDegCon = connectionService.getAllFirstDegConnection(userId);
        return new ResponseEntity<>(firstDegCon , HttpStatus.OK);
    }

}
