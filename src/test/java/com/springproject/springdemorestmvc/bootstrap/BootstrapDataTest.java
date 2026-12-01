package com.springproject.springdemorestmvc.bootstrap;

import com.springproject.springdemorestmvc.repositories.BeerRepository;
import com.springproject.springdemorestmvc.repositories.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class BootstrapDataTest {

    @Autowired
    BeerRepository beerRepository;
    @Autowired
    CustomerRepository customerRepository;

    BootstrapData bootstrapData;

    @BeforeEach
    void setUp() {
        bootstrapData = new BootstrapData(beerRepository, customerRepository);
    }

    @Test
    void test() throws Exception {
        bootstrapData.run(null);

        assertThat(beerRepository.count()).isEqualTo(3L);
        assertThat(customerRepository.count()).isEqualTo(3L);
    }
}