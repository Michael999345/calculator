package com.example.demo8.repository;

import com.example.demo8.entity.Calculation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CalculationRepository extends JpaRepository<Calculation, Long>{
    List<Calculation> findByOrderByCreatedAtDesc();
}


