package edu.hyf.BankingApp.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    @OneToMany(mappedBy ="customer",  cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<Account> accounts;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;



    }

