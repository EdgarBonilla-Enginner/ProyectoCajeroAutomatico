package com.utc.gimnasio.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.utc.gimnasio.model.Socio;

import java.util.Optional;




public interface SocioRepository extends MongoRepository<Socio, String>{

    Optional<Socio> findByCarnet(String carnet);
}
