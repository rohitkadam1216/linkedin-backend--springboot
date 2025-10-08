package com.personalProkect.linkedInProject.ConnectionsService.services;


import com.personalProkect.linkedInProject.ConnectionsService.enitity.ConnectionNode;
import com.personalProkect.linkedInProject.ConnectionsService.repositories.ConnectionNodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConnectionService {

    private final ConnectionNodeRepository connectionNodeRepository;


    public List<ConnectionNode> getAllFirstDegConnection(Long userId) {
        return connectionNodeRepository.findFirstDegreeConnections(userId);
    }
}
