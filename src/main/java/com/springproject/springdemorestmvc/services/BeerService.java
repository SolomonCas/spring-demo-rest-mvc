package com.springproject.springdemorestmvc.services;

import com.springproject.springdemorestmvc.model.Beer;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface BeerService {


//    Beer getBeerById(UUID id);
    Optional<Beer> getBeerById(UUID id);
    List<Beer> listBeers();

    Beer saveNewBeer(Beer beer);

    void updateBeerById(UUID uuid, Beer beer);

    void deleteBeerById(UUID uuid);

    void patchBeerById(UUID uuid, Beer beer);
}
