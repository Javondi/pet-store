package pet.store.entity;

import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Store {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long storeId;

    private String storeName;
    private String address;
    private String city;
    private String state;
    private String zip;

    @OneToMany(mappedBy = "store", cascade = CascadeType.ALL)
    private List<Pet> pets;
    @OneToMany(mappedBy = "store", cascade = CascadeType.ALL)
    private List<Customer> customers;

    @OneToMany(mappedBy = "store", cascade = CascadeType.ALL)
    private List<Purchase> purchases;
}
