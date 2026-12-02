package com.springproject.springdemorestmvc.services;

import com.springproject.springdemorestmvc.model.BeerDTO;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface BeerService {


//    Beer getBeerById(UUID id);
    Optional<BeerDTO> getBeerById(UUID id);
    List<BeerDTO> listBeers();

    BeerDTO saveNewBeer(BeerDTO beerDTO);

    Optional<BeerDTO> updateBeerById(UUID uuid, BeerDTO beerDTO);

    Boolean deleteBeerById(UUID uuid);

    Optional<BeerDTO> patchBeerById(UUID uuid, BeerDTO beerDTO);
}
