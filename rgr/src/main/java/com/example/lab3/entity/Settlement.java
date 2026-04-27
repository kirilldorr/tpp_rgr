package com.example.lab3.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "settlements")
@Data
@NoArgsConstructor
public class Settlement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private Integer population;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "oblast_id")
    @ToString.Exclude
    @JsonIgnore
    private Oblast oblast;
}
