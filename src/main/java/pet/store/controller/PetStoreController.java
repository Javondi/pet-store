package pet.store.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import pet.store.entity.Customer;
import pet.store.entity.Pet;
import pet.store.entity.Purchase;
import pet.store.entity.Store;
import pet.store.service.PetStoreService;

@RestController
@RequestMapping("/stores")
public class PetStoreController {

    private final PetStoreService service;

    public PetStoreController(PetStoreService service) {
        this.service = service;
    }

    // -----------------------------
    // STORE ENDPOINTS
    // -----------------------------

    @PostMapping
    public Store createStore(@RequestBody Store store) {
        return service.saveStore(store);
    }

    @GetMapping("/{storeId}")
    public Store getStore(@PathVariable Long storeId) {
        return service.getStoreById(storeId);
    }

    // -----------------------------
    // PET ENDPOINTS
    // -----------------------------

    @PostMapping("/{storeId}/pets")
    public Pet addPet(
            @PathVariable Long storeId,
            @RequestBody Pet pet) {

        return service.addPetToStore(storeId, pet);
    }

    @GetMapping("/{storeId}/pets")
    public List<Pet> getPetsByStore(@PathVariable Long storeId) {
        return service.getPetsByStore(storeId);
    }

    // -----------------------------
    // CUSTOMER ENDPOINTS
    // -----------------------------

    @PostMapping("/{storeId}/customers")
    public Customer addCustomer(
            @PathVariable Long storeId,
            @RequestBody Customer customer) {

        return service.addCustomerToStore(storeId, customer);
    }

    // -----------------------------
    // PURCHASE ENDPOINTS
    // -----------------------------

    @PostMapping("/purchase/{customerId}/{petId}")
    public Purchase purchasePet(
            @PathVariable Long customerId,
            @PathVariable Long petId,
            @RequestBody Purchase purchase) {

        return service.recordPurchase(customerId, petId, purchase);
    }
}
