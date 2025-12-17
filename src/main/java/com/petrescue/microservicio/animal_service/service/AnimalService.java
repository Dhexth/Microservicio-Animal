package com.petrescue.microservicio.animal_service.service;

import org.springframework.stereotype.Service;
import com.petrescue.microservicio.animal_service.repository.AnimalRepository;
import com.petrescue.microservicio.animal_service.model.Animal;
import java.util.List;
import java.util.Optional;

@Service
public class AnimalService {
    private final AnimalRepository repo;
    public AnimalService(AnimalRepository repo) { this.repo = repo; }

    public List<Animal> findAll() { return repo.findAll(); }
    public Optional<Animal> findById(String id) { return repo.findById(id); }
    public Animal create(Animal a) { return repo.save(a); }
    public Optional<Animal> update(String id, Animal incoming) {
        return repo.findById(id).map(existing -> {
            existing.setName(incoming.getName());
            existing.setType(incoming.getType());
            existing.setBreed(incoming.getBreed());
            existing.setStatus(incoming.getStatus());
            existing.setLocation(incoming.getLocation());
            existing.setDescription(incoming.getDescription());
            existing.setContactName(incoming.getContactName());
            existing.setContactPhone(incoming.getContactPhone());
            existing.setContactEmail(incoming.getContactEmail());
            existing.setColor(incoming.getColor());
            existing.setSize(incoming.getSize());
            return repo.save(existing);
        });
    }
    public void delete(String id) { repo.deleteById(id); }
    public List<Animal> findByStatus(String status) { return repo.findByStatusOrderByNameAsc(status); }
}
