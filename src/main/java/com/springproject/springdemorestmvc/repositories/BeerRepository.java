package com.springproject.springdemorestmvc.repositories;

import com.springproject.springdemorestmvc.entities.Beer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BeerRepository extends JpaRepository<Beer, UUID> {
    List<Beer> id(UUID id);
}
