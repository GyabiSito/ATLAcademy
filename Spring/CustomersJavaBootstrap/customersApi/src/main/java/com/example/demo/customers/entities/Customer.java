package com.example.demo.customers.entities;

import jakarta.persistence.*;
import lombok.*;

//@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
//@ToString
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    private String address;
}
