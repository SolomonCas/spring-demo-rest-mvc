package com.springproject.springdemorestmvc.services;

import com.springproject.springdemorestmvc.model.BeerDTO;
import com.springproject.springdemorestmvc.model.BeerStyle;
import org.springframework.data.domain.Page;

import java.util.Optional;
import java.util.UUID;


public interface BeerService {


//    Beer getBeerById(UUID id);
    Optional<BeerDTO> getBeerById(UUID id);
    Page<BeerDTO> listBeers(String beerName, BeerStyle style, Boolean showInventory, Integer pageNumber, Integer pageSize);

    BeerDTO saveNewBeer(BeerDTO beerDTO);

    Optional<BeerDTO> updateBeerById(UUID uuid, BeerDTO beerDTO);

    Boolean deleteBeerById(UUID uuid);

    Optional<BeerDTO> patchBeerById(UUID uuid, BeerDTO beerDTO);
}
