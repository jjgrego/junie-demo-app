package com.jjgrego.junidemo.services;

import com.jjgrego.junidemo.entities.Beer;

import java.util.List;
import java.util.Optional;

public interface BeerService {
    List<Beer> listBeers();
    Optional<Beer> getBeerById(Integer id);
    Beer saveNewBeer(Beer beer);

    Optional<Beer> updateBeerById(Integer beerId, Beer beer);

    Boolean deleteBeerById(Integer beerId);
}
