package com.example.lab3.repository;

import com.example.lab3.entity.Oblast;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OblastRepository extends JpaRepository<Oblast, Long> {
    List<Oblast> findByRegionId(Long regionId);
}
