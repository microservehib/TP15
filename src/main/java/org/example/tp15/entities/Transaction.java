package org.example.tp15.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double montant;

    private LocalDate date;

    @Enumerated(EnumType.STRING) // store enum as String in DB
    private TypeTransaction type;

    @ManyToOne // Many transactions can belong to one compte
    @JoinColumn(name = "compte_id")
    private Compte compte;
}
