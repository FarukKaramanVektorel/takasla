package com.takasla.data.model;

// ==========================================
// 4.1. KULLANICI ETKİLEŞİMİ (USER_INTERACTIONS) ENTITY
// ==========================================

import com.takasla.data.enums.InteractionType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

// Kullanıcı Etkileşimi
@Entity
@Table(name = "user_interactions", indexes = {
        // Tavsiye sorguları için hızlandırma indexi
        @Index(name = "idx_user_product_type", columnList = "user_id, product_id, type")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = {"id"})
public class UserInteraction { // Kullanıcı Etkileşimi

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Birincil Anahtar

    // --- İLİŞKİLER (Çok-e-1) ---

    // UserInteraction -> User
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user; // Etkileşimi Yapan Kullanıcı

    // UserInteraction -> Product
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product; // Etkileşim Kurulan Ürün

    // --- ALANLAR ---

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InteractionType type; // Etkileşim Türü (VIEW, CLICK vb.)

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now(); // Oluşturulma Zamanı (Sıklık için kritik)

    // *Getter/Setter ve Constructor'lar eklenecektir.*
}
