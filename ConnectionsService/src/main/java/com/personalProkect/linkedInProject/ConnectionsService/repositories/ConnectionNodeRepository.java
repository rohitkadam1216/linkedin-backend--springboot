package com.personalProkect.linkedInProject.ConnectionsService.repositories;

import com.personalProkect.linkedInProject.ConnectionsService.enitity.ConnectionNode;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConnectionNodeRepository extends Neo4jRepository<ConnectionNode ,Long> {
    Optional<ConnectionNode> findByUserId(Long userId);

    @Query("""
MATCH (personA:User)-[:CONNECTED_TO]-(personB:User)
WHERE personA.userId = $userId
RETURN DISTINCT personB
""")
    List<ConnectionNode> findFirstDegreeConnections(Long userId);
}
