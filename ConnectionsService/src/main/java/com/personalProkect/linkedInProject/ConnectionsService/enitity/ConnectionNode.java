package com.personalProkect.linkedInProject.ConnectionsService.enitity;

import lombok.Data;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("User") // Match the Neo4j label exactly
@Data
public class ConnectionNode {

    @Id
    @GeneratedValue
    private Long id;

    @Property("userId") // Match property name in Neo4j
    private Long userId;

    @Property("name") // Match property name in Neo4j
    private String name;
}
