package com.petrescue.microservicio.animal_service.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import com.petrescue.microservicio.animal_service.model.Animal;
import com.petrescue.microservicio.animal_service.service.AnimalService;
import com.petrescue.microservicio.animal_service.assemblers.AnimalAssembler;

@RestController
@RequestMapping("/api/animals")
public class AnimalController {
    private final AnimalService service;
    private final AnimalAssembler assembler;
    public AnimalController(AnimalService service, AnimalAssembler assembler){ this.service = service; this.assembler = assembler; }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<Animal>>> getAll(){
        List<EntityModel<Animal>> list = service.findAll().stream().map(assembler::toModel).collect(Collectors.toList());
        return ResponseEntity.ok(CollectionModel.of(list));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Animal>> getById(@PathVariable String id){
        return service.findById(id).map(assembler::toModel).map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<EntityModel<Animal>> create(@RequestBody Animal body){
        Animal created = service.create(body);
        return ResponseEntity.status(HttpStatus.CREATED).body(assembler.toModel(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<Animal>> update(@PathVariable String id, @RequestBody Animal body){
        return service.update(id, body).map(assembler::toModel).map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<CollectionModel<EntityModel<Animal>>> byStatus(@PathVariable String status){
        List<EntityModel<Animal>> list = service.findByStatus(status).stream().map(assembler::toModel).collect(Collectors.toList());
        return ResponseEntity.ok(CollectionModel.of(list));
    }
}
