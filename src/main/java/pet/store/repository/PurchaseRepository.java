package pet.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pet.store.entity.Purchase;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {

}
