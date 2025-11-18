package com.jojosaka.grillbros.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "branches")
public class Branch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String branchName;
    private String address;
    private String contactNumber;
    private String openingHours;
    private String managerName;

    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Order> orders;

    public Branch(String branchName, String address, String contactNumber, String openingHours, String managerName) {
        this.branchName = branchName;
        this.address = address;
        this.contactNumber = contactNumber;
        this.openingHours = openingHours;
        this.managerName = managerName;
    }
}
