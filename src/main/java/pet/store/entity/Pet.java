package pet.store.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String type;
    private Double price;

    @ManyToOne
    @JoinColumn(name = "store_id")
    private Store store;
}
