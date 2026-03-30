package com.example.User.Service;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users") // "user" කියන එක H2 Database එකේ තහනම් වචනයක් නිසා Table නම "users" ලෙස වෙනස් කළා
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
}