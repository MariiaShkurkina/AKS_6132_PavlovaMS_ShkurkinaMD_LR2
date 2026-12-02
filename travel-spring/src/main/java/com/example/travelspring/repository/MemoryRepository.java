package com.example.travelspring.repository;

import com.example.travelspring.entity.Memory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemoryRepository extends JpaRepository<Memory, Integer> {
}
