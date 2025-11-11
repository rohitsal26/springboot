package com.java.user.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "'user'")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private Double creditBalance;
}
