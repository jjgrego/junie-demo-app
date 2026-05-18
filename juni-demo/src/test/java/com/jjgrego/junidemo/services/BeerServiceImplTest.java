package com.jjgrego.junidemo.services;

import com.jjgrego.junidemo.entities.Beer;
import com.jjgrego.junidemo.repositories.BeerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BeerServiceImplTest {

    @Mock
    BeerRepository beerRepository;

    @InjectMocks
    BeerServiceImpl beerService;

    Beer testBeer;

    @BeforeEach
    void setUp() {
        testBeer = Beer.builder()
                .id(1)
                .beerName("Test Beer")
                .beerStyle("IPA")
                .upc("123456")
                .price(new BigDecimal("12.99"))
                .quantityOnHand(100)
                .build();
    }

    @Test
    void listBeers() {
        given(beerRepository.findAll()).willReturn(Arrays.asList(testBeer));

        List<Beer> beers = beerService.listBeers();

        assertThat(beers.size()).isEqualTo(1);
        verify(beerRepository).findAll();
    }

    @Test
    void getBeerById() {
        given(beerRepository.findById(1)).willReturn(Optional.of(testBeer));

        Optional<Beer> beerOptional = beerService.getBeerById(1);

        assertThat(beerOptional.isPresent()).isTrue();
        assertThat(beerOptional.get().getId()).isEqualTo(1);
        verify(beerRepository).findById(1);
    }

    @Test
    void saveNewBeer() {
        given(beerRepository.save(any(Beer.class))).willReturn(testBeer);

        Beer savedBeer = beerService.saveNewBeer(testBeer);

        assertThat(savedBeer).isNotNull();
        verify(beerRepository).save(any(Beer.class));
    }

    @Test
    void updateBeerById() {
        given(beerRepository.findById(1)).willReturn(Optional.of(testBeer));
        given(beerRepository.save(any(Beer.class))).willReturn(testBeer);

        Optional<Beer> updatedBeer = beerService.updateBeerById(1, testBeer);

        assertThat(updatedBeer.isPresent()).isTrue();
        verify(beerRepository).findById(1);
        verify(beerRepository).save(any(Beer.class));
    }

    @Test
    void deleteBeerById() {
        given(beerRepository.existsById(1)).willReturn(true);

        Boolean result = beerService.deleteBeerById(1);

        assertThat(result).isTrue();
        verify(beerRepository).existsById(1);
        verify(beerRepository).deleteById(1);
    }

    @Test
    void deleteBeerByIdNotFound() {
        given(beerRepository.existsById(1)).willReturn(false);

        Boolean result = beerService.deleteBeerById(1);

        assertThat(result).isFalse();
        verify(beerRepository).existsById(1);
        verify(beerRepository, times(0)).deleteById(anyInt());
    }
}
