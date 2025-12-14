package pet.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pet.store.entity.Store;

public interface StoreRepository extends JpaRepository<Store, Long> {

}
