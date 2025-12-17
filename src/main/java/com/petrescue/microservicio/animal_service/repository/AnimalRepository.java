package com.petrescue.microservicio.animal_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.petrescue.microservicio.animal_service.model.Animal;
import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, String> {
    List<Animal> findByStatusOrderByNameAsc(String status);
    List<Animal> findByNameContainingIgnoreCase(String name);
    List<Animal> findByType(String type);
}
