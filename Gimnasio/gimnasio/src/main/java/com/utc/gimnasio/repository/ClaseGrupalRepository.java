package com.utc.gimnasio.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.utc.gimnasio.model.ClaseGrupal;


public interface ClaseGrupalRepository extends MongoRepository<ClaseGrupal, String> {

}
