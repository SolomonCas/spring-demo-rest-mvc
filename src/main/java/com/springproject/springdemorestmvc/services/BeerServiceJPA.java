package com.springproject.springdemorestmvc.services;

import com.springproject.springdemorestmvc.mappers.BeerMapper;
import com.springproject.springdemorestmvc.model.BeerDTO;
import com.springproject.springdemorestmvc.repositories.BeerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

@Service
@Primary
@RequiredArgsConstructor
public class BeerServiceJPA implements BeerService {
    private final BeerRepository beerRepository;
    private final BeerMapper beerMapper;



    @Override
    public Optional<BeerDTO> getBeerById(UUID id) {
        return Optional.ofNullable(beerMapper.beerToBeerDto(beerRepository.findById(id)
                .orElse(null)));
    }

    @Override
    public List<BeerDTO> listBeers() {
        return beerRepository.findAll()
                .stream()
                .map(beerMapper::beerToBeerDto)
                .collect(Collectors.toList());
    }

    @Override
    public BeerDTO saveNewBeer(BeerDTO beerDTO) {
        return beerMapper.beerToBeerDto(beerRepository.save(beerMapper.beerDtoToBeer(beerDTO)));
    }

    @Override
    public Optional<BeerDTO> updateBeerById(UUID uuid, BeerDTO beerDTO) {

        AtomicReference<Optional<BeerDTO>> atomicReference = new AtomicReference<>();

        beerRepository.findById(uuid).ifPresentOrElse(beer -> {
            beer.setBeerStyle(beerDTO.getBeerStyle());
            beer.setName(beerDTO.getName());
            beer.setUpc(beerDTO.getUpc());
            beer.setPrice(beerDTO.getPrice());

            atomicReference.set(Optional.of(beerMapper.beerToBeerDto(beerRepository.save(beer))));
        }, () -> {
            atomicReference.set(Optional.empty());
        });

        return atomicReference.get();
    }

    @Override
    public Boolean deleteBeerById(UUID uuid) {
        if (!beerRepository.existsById(uuid)) return false;

        beerRepository.deleteById(uuid);
        return true;
    }

    @Override
    public Optional<BeerDTO> patchBeerById(UUID uuid, BeerDTO beerDTO) {
        AtomicReference<Optional<BeerDTO>> atomicReference = new AtomicReference<>();

        beerRepository.findById(uuid).ifPresentOrElse(existing -> {
            if (beerDTO.getBeerStyle() != null) {
                existing.setBeerStyle(beerDTO.getBeerStyle());
            }
            if (beerDTO.getName() != null && !beerDTO.getName().isEmpty()) {
                existing.setName(beerDTO.getName());
            }
            if (beerDTO.getPrice() != null) {
                existing.setPrice(beerDTO.getPrice());
            }
            if (beerDTO.getQuantityOnHand() != null) {
                existing.setQuantityOnHand(beerDTO.getQuantityOnHand());
            }
            if (beerDTO.getUpc() != null && !beerDTO.getUpc().isEmpty()) {
                existing.setUpc(beerDTO.getUpc());
            }

            atomicReference.set(Optional.of(beerMapper.beerToBeerDto(beerRepository.save(existing))));
        }, () -> {
            atomicReference.set(Optional.empty());
        });

        return atomicReference.get();
    }
}
