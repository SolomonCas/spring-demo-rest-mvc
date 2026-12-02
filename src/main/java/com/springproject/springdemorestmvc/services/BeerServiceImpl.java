package com.springproject.springdemorestmvc.services;

import com.springproject.springdemorestmvc.model.BeerDTO;
import com.springproject.springdemorestmvc.model.BeerStyle;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Slf4j
@Service
public class BeerServiceImpl implements BeerService {

    private Map<UUID, BeerDTO> beerMap;

    public BeerServiceImpl() {
        this.beerMap = new HashMap<>();

        BeerDTO beerDTO1 = BeerDTO.builder()
                .id(UUID.randomUUID())
                .version(1)
                .name("Galaxy Cat")
                .beerStyle(BeerStyle.PALE_ALE)
                .upc("12356")
                .price(new BigDecimal("12.99"))
                .quantityOnHand(122)
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now())
                .build();

        BeerDTO beerDTO2 = BeerDTO.builder()
                .id(UUID.randomUUID())
                .version(1)
                .name("Crank")
                .beerStyle(BeerStyle.PALE_ALE)
                .upc("12356222")
                .price(new BigDecimal("11.99"))
                .quantityOnHand(392)
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now())
                .build();

        BeerDTO beerDTO3 = BeerDTO.builder()
                .id(UUID.randomUUID())
                .version(1)
                .name("Sunshine City")
                .beerStyle(BeerStyle.IPA)
                .upc("12356")
                .price(new BigDecimal("13.99"))
                .quantityOnHand(144)
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now())
                .build();

        beerMap.put(beerDTO1.getId(), beerDTO1);
        beerMap.put(beerDTO2.getId(), beerDTO2);
        beerMap.put(beerDTO3.getId(), beerDTO3);
    }

    @Override
    public List<BeerDTO> listBeers() {
        return new ArrayList<>(beerMap.values());
    }

    @Override
    public BeerDTO saveNewBeer(BeerDTO beerDTO) {
        BeerDTO savedBeerDTO = BeerDTO.builder()
                .id(UUID.randomUUID())
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now())
                .name(beerDTO.getName())
                .beerStyle(beerDTO.getBeerStyle())
                .quantityOnHand(beerDTO.getQuantityOnHand())
                .upc(beerDTO.getUpc())
                .version(beerDTO.getVersion())
                .price(beerDTO.getPrice())
                .build();
        beerMap.put(savedBeerDTO.getId(), savedBeerDTO);
        return savedBeerDTO;
    }

    @Override
    public Optional<BeerDTO> updateBeerById(UUID uuid, BeerDTO beerDTO) {
        BeerDTO existing = beerMap.get(uuid);

        existing.setBeerStyle(beerDTO.getBeerStyle());
        existing.setName(beerDTO.getName());
        existing.setPrice(beerDTO.getPrice());
        existing.setQuantityOnHand(beerDTO.getQuantityOnHand());
        existing.setUpc(beerDTO.getUpc());
        existing.setUpdatedDate(LocalDateTime.now());

        beerMap.put(existing.getId(), existing);
        return Optional.of(existing);
    }

    @Override
    public Boolean deleteBeerById(UUID uuid) {
        return beerMap.remove(uuid) != null;
    }

    @Override
    public Optional<BeerDTO> patchBeerById(UUID uuid, BeerDTO beerDTO) {
        BeerDTO existing = beerMap.get(uuid);
        boolean isChanged = false;
        if (beerDTO.getBeerStyle() != null) {
            existing.setBeerStyle(beerDTO.getBeerStyle());
            isChanged = true;
        }
        if (beerDTO.getName() != null && !beerDTO.getName().isEmpty()) {
            existing.setName(beerDTO.getName());
            isChanged = true;
        }
        if (beerDTO.getPrice() != null) {
            existing.setPrice(beerDTO.getPrice());
            isChanged = true;
        }
        if (beerDTO.getQuantityOnHand() != null) {
            existing.setQuantityOnHand(beerDTO.getQuantityOnHand());
            isChanged = true;
        }
        if (beerDTO.getUpc() != null && !beerDTO.getUpc().isEmpty()) {
            existing.setUpc(beerDTO.getUpc());
            isChanged = true;
        }


        if (isChanged) {
            existing.setUpdatedDate(LocalDateTime.now());
        }

        return Optional.of(existing);
    }

    @Override
    public Optional<BeerDTO> getBeerById(UUID id) {

        log.debug("Get Beer by Id - in service. Id: " + id.toString());

        return Optional.of(beerMap.get(id));
    }
}
