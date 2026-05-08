package com.example.esercizioCRUD;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    Page<Car> findByModelNameContaining(String modelName, Pageable pageable);
}