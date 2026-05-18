package com.jjgrego.junidemo.repositories;

import com.jjgrego.junidemo.entities.Beer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeerRepository extends JpaRepository<Beer, Integer> {
}
