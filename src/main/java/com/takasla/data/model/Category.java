package com.takasla.data.model;

// ==========================================
// 3.1. KATEGORİ (CATEGORY) ENTITY
// ==========================================

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

// Kategori
@Entity
@Table(name = "categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = {"id"})
public class Category { // Kategori

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Birincil Anahtar

    @Column(unique = true, nullable = false)
    private String name; // Kategori Adı (Örn: Elektronik, Kitap)

    @Column(unique = true)
    private String slug; // URL Dostu Ad

    // --- İLİŞKİLER ---

    // Category -> Products (1-e-Çok)
    // Kategori silinirse, o kategoriye ait ürünlerin kategori alanı null olamaz (DBML'de delete: restrict).
    // Bu nedenle CascadeType kullanılmaz. Ürünler önce başka bir kategoriye taşınmalıdır.
    @OneToMany(mappedBy = "category")
    private Set<Product> products = new HashSet<>(); // Bu Kategoriye Ait Ürünler

}
