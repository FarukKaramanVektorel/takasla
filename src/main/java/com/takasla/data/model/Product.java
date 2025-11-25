package com.takasla.data.model;

// ==========================================
// 3.2. ÜRÜN (PRODUCT) ENTITY
// ==========================================

import com.takasla.data.converter.StringArrayConverter;
import com.takasla.data.enums.ProductStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
// StringArrayConverter ve InteractionType'ın tanımlı olduğu varsayılmıştır.

// Ürün
@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = {"id"})
public class Product { // Ürün

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Birincil Anahtar

    // --- İLİŞKİLER (Çok-e-1) ---

    // Product -> User (Owner)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner; // Ürünün Sahibi

    // Product -> Category
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category; // Ait Olduğu Kategori

    // --- ALANLAR ---

    @Column(nullable = false)
    private String title; // Başlık

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description; // Açıklama

    @Column(name = "estimated_value_credit", nullable = false, precision = 10, scale = 2)
    private Double estimatedValueCredit; // Takas Değeri Puanı (BigDecimal tavsiye edilir)

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductStatus status = ProductStatus.LISTED; // Durum

    // Görüntü URL'leri için Array/Set kullanımı, veritabanına bağlı olarak (PostgreSQL ARRAY) Converter gerektirir.
    @Convert(converter = StringArrayConverter.class) // Varsayımsal Converter
    @Column(name = "image_urls", columnDefinition = "TEXT")
    private Set<String> imageUrls = new HashSet<>(); // Resim URL'leri

    @Column(name = "preffered_trade_item_description")
    private String prefferedTradeItemDescription; // Sahibin İstediği Takas Eşyası

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now(); // Oluşturulma Zamanı

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now(); // Güncellenme Zamanı

    // --- İLİŞKİLER (1-e-Çok) ---

    // Product -> TradeOffers (Teklif Alan Ürün)
    @OneToMany(mappedBy = "requestedProduct")
    // delete: restrict olduğu için Cascade kullanılmaz. Ürün takasa açıkken teklifler silinmez.
    private Set<TradeOffer> requestedOffers = new HashSet<>(); // Bu Ürüne Yapılan Teklifler

    // Product -> UserInteractions (Etkileşim)
    // Ürün silinirse, bu ürüne ait etkileşim geçmişi de silinir.
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UserInteraction> interactions = new HashSet<>(); // Etkileşim Geçmişi


}
