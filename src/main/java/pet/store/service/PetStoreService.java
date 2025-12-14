package pet.store.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pet.store.entity.Customer;
import pet.store.entity.Pet;
import pet.store.entity.Purchase;
import pet.store.entity.Store;
import pet.store.repository.CustomerRepository;
import pet.store.repository.PetRepository;
import pet.store.repository.PurchaseRepository;
import pet.store.repository.StoreRepository;

@Service
@Transactional
public class PetStoreService {

    private final StoreRepository storeRepo;
    private final PetRepository petRepo;
    private final CustomerRepository customerRepo;
    private final PurchaseRepository purchaseRepo;

    public PetStoreService(
            StoreRepository storeRepo,
            PetRepository petRepo,
            CustomerRepository customerRepo,
            PurchaseRepository purchaseRepo) {

        this.storeRepo = storeRepo;
        this.petRepo = petRepo;
        this.customerRepo = customerRepo;
        this.purchaseRepo = purchaseRepo;
    }

    // -----------------------------
    // STORE
    // -----------------------------

    public Store saveStore(Store store) {
        return storeRepo.save(store);
    }

    public Store getStoreById(Long storeId) {
        return storeRepo.findById(storeId)
                .orElseThrow(() ->
                        new NoSuchElementException("Store not found: " + storeId));
    }

    // -----------------------------
    // PET
    // -----------------------------

    public Pet addPetToStore(Long storeId, Pet pet) {
        Store store = getStoreById(storeId);
        pet.setStore(store);
        return petRepo.save(pet);
    }

    public List<Pet> getPetsByStore(Long storeId) {
        Store store = getStoreById(storeId);
        return store.getPets();
    }

    // -----------------------------
    // CUSTOMER
    // -----------------------------

    public Customer addCustomerToStore(Long storeId, Customer customer) {
        Store store = getStoreById(storeId);
        customer.setStore(store);
        return customerRepo.save(customer);
    }

    public Customer getCustomerById(Long customerId) {
        return customerRepo.findById(customerId)
                .orElseThrow(() ->
                        new NoSuchElementException("Customer not found: " + customerId));
    }

    // -----------------------------
    // PURCHASE
    // -----------------------------

    public Purchase recordPurchase(Long customerId, Long petId, Purchase purchase) {
        Customer customer = getCustomerById(customerId);
        Pet pet = petRepo.findById(petId)
                .orElseThrow(() ->
                        new NoSuchElementException("Pet not found: " + petId));

        purchase.setCustomer(customer);
        purchase.setPet(pet);

        return purchaseRepo.save(purchase);
    }
}
