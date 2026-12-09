package com.springproject.springdemorestmvc.repositories;

import com.springproject.springdemorestmvc.bootstrap.BootstrapData;
import com.springproject.springdemorestmvc.entities.Beer;
import com.springproject.springdemorestmvc.model.BeerStyle;
import com.springproject.springdemorestmvc.services.BeerCSVServiceImpl;
import jakarta.validation.ConstraintViolationException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Import({BootstrapData.class, BeerCSVServiceImpl.class})
class BeerRepositoryTest {

    @Autowired
    BeerRepository beerRepository;

    @Test
    void testGetBeerByName() {
        List<Beer> beers = beerRepository.findAllByNameIsLikeIgnoreCase("%IPA%", null).getContent();

        assertThat(beers.size()).isEqualTo(336);
    }

    @Test
    void testSaveBeerNameTooLong() {

        assertThrows(ConstraintViolationException.class, () -> {
            Beer savedBeer = beerRepository.save(Beer.builder()
                    .name("TestTestTestTestTestTestTestTestTestTestTestTestTestTestTestTestTestTestTestTestTestTestTestTest")
                    .beerStyle(BeerStyle.ALE)
                    .price(new BigDecimal("1.00"))
                    .upc("12345")
                    .build());

            beerRepository.flush();
        });


    }

    @Test
    void testSaveBeer() {
        Beer savedBeer = beerRepository.save(Beer.builder()
                .name("Test")
                .beerStyle(BeerStyle.ALE)
                .price(new BigDecimal("1.00"))
                .upc("12345")
                .build());

        beerRepository.flush();

        assertThat(savedBeer).isNotNull();
        assertThat(savedBeer.getId()).isNotNull();
    }
}