package com.jjgrego.junidemo.repositories;

import com.jjgrego.junidemo.entities.Beer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles("test")
@SpringBootTest
class BeerRepositoryTest {

    @Autowired
    BeerRepository beerRepository;

    @Test
    void testSaveBeer() {
        Beer savedBeer = beerRepository.save(Beer.builder()
                .beerName("My Beer")
                .beerStyle("PALE_ALE")
                .upc("12345")
                .price(new BigDecimal("12.99"))
                .build());

        beerRepository.flush();

        assertThat(savedBeer).isNotNull();
        assertThat(savedBeer.getId()).isNotNull();
    }

    @Test
    void testUpdateBeer() {
        Beer savedBeer = beerRepository.save(Beer.builder()
                .beerName("My Beer")
                .beerStyle("PALE_ALE")
                .upc("12345")
                .price(new BigDecimal("12.99"))
                .build());

        beerRepository.flush();

        Beer fetchedBeer = beerRepository.findById(savedBeer.getId()).get();
        fetchedBeer.setBeerName("Updated Beer");
        Beer updatedBeer = beerRepository.save(fetchedBeer);

        beerRepository.flush();

        assertThat(updatedBeer.getBeerName()).isEqualTo("Updated Beer");
    }

    @Test
    void testDeleteBeer() {
        Beer savedBeer = beerRepository.save(Beer.builder()
                .beerName("My Beer")
                .beerStyle("PALE_ALE")
                .upc("12345")
                .price(new BigDecimal("12.99"))
                .build());

        beerRepository.flush();

        beerRepository.delete(savedBeer);
        beerRepository.flush();

        assertThat(beerRepository.findById(savedBeer.getId())).isEmpty();
    }
}
