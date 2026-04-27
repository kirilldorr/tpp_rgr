package com.example.lab3.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
@Table(name = "oblasts")
@Data
@NoArgsConstructor
public class Oblast {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "region_id")
    @ToString.Exclude
    @JsonIgnore
    private Region region;

    @OneToMany(mappedBy = "oblast", cascade = CascadeType.ALL)
    private List<Settlement> settlements;
}
