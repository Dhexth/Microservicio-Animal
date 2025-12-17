package com.petrescue.microservicio.animal_service.assemblers;

import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.hateoas.EntityModel;
import org.springframework.stereotype.Component;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import com.petrescue.microservicio.animal_service.controller.AnimalController;
import com.petrescue.microservicio.animal_service.model.Animal;

@Component
public class AnimalAssembler extends RepresentationModelAssemblerSupport<Animal, EntityModel<Animal>> {
    public AnimalAssembler(){ super(AnimalController.class, (Class<EntityModel<Animal>>) (Object) EntityModel.class); }
    @Override
    public EntityModel<Animal> toModel(Animal a) {
        EntityModel<Animal> model = EntityModel.of(a);
        model.add(linkTo(methodOn(AnimalController.class).getById(a.getId())).withSelfRel());
        model.add(linkTo(methodOn(AnimalController.class).getAll()).withRel("animals"));
        return model;
    }
}
