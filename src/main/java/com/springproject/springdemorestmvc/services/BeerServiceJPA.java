package com.springproject.springdemorestmvc.services;

import com.springproject.springdemorestmvc.entities.Beer;
import com.springproject.springdemorestmvc.mappers.BeerMapper;
import com.springproject.springdemorestmvc.model.BeerDTO;
import com.springproject.springdemorestmvc.model.BeerStyle;
import com.springproject.springdemorestmvc.repositories.BeerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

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

    public final static int DEFAULT_PAGE = 0;
    public final static int DEFAUlT_PAGE_SIZE = 25;
    public final static int MAX_PAGE_SIZE = 1000;


    @Override
    public Optional<BeerDTO> getBeerById(UUID id) {
        return Optional.ofNullable(beerMapper.beerToBeerDto(beerRepository.findById(id)
                .orElse(null)));
    }

    @Override
    public Page<BeerDTO> listBeers(String beerName, BeerStyle style, Boolean showInventory,
                                   Integer pageNumber, Integer pageSize) {

        PageRequest pageRequest = buildPageRequest(pageNumber, pageSize);

        Page<Beer> beerPage;

        if (StringUtils.hasText(beerName) && style == null) {
            beerPage = listBeersByName(beerName, pageRequest);
        }
        else if (!StringUtils.hasText(beerName) && style != null) {
            beerPage = listBeersByStyle(style, pageRequest);
        }
        else if (StringUtils.hasText(beerName) && style != null) {
            beerPage = listBeersByNameAndStyle(beerName, style, pageRequest);
        }
        else {
            beerPage = beerRepository.findAll(pageRequest);
        }

        if (showInventory != null && !showInventory) {
            beerPage.forEach(beer -> {
                beer.setQuantityOnHand(null);
            });
        }

        return beerPage.map(beerMapper::beerToBeerDto);
    }

    public PageRequest buildPageRequest(Integer pageNumber, Integer pageSize) {
        int queryPageNumber = DEFAULT_PAGE;
        int queryPageSize = DEFAUlT_PAGE_SIZE;

        if (pageNumber != null && pageNumber > 0) {
            queryPageNumber = pageNumber - 1;
        }
        if (pageSize != null) {
            if (pageSize > MAX_PAGE_SIZE) {
                queryPageSize = MAX_PAGE_SIZE;
            }
            else {
                queryPageSize = pageSize;
            }
        }

        Sort sort = Sort.by(Sort.Order.asc("name"));

        return PageRequest.of(queryPageNumber, queryPageSize, sort);
    }

    private Page<Beer> listBeersByNameAndStyle(String name, BeerStyle style, Pageable pageable) {
        return beerRepository.findAllByNameIsLikeIgnoreCaseAndBeerStyle("%"+name+"%", style, pageable);
    }

    private Page<Beer> listBeersByName(String name, Pageable pageable) {
        return beerRepository.findAllByNameIsLikeIgnoreCase("%"+name+"%", pageable);
    }

    private Page<Beer> listBeersByStyle(BeerStyle style, Pageable pageable) {
        return beerRepository.findAllByBeerStyle(style, pageable);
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
