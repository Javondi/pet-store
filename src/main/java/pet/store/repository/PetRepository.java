package pet.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pet.store.entity.Pet;

public interface PetRepository extends JpaRepository<Pet, Long> {

}
