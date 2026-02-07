package com.banking.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter@Setter@ToString@NoArgsConstructor@AllArgsConstructor
public class Customers extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long CustomerId;

    private String name;

    private String email;

    @Column(name = "mobile_number")
    private String mobile;

}
