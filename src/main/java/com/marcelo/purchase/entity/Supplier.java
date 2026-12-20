package com.marcelo.purchase.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "suppliers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 50)
    private String taxId;

    @Column(length = 150)
    private String email;

    @Column(length = 50)
    private String phone;

    @Builder.Default
    @Column(nullable = false)
    private boolean active = true;
}