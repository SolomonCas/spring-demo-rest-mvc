package com.springproject.springdemorestmvc.mappers;

import com.springproject.springdemorestmvc.entities.Beer;
import com.springproject.springdemorestmvc.model.BeerDTO;
import org.mapstruct.Mapper;

@Mapper
public interface BeerMapper {
    Beer beerDtoToBeer(BeerDTO beerDTO);

    BeerDTO beerToBeerDto(Beer beer);
}
