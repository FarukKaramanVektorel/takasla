package com.takasla.data.model;

// ==========================================
// 5.2. TAKAS GEÇMİŞİ (TRADE_HISTORY) ENTITY
// ==========================================

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

// Takas Geçmişi
@Entity
@Table(name = "trade_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = {"id"})
public class TradeHistory { // Takas Geçmişi

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Birincil Anahtar

    // --- İLİŞKİLER (1-e-1) ---

    // TradeHistory -> TradeOffer
    // delete: restrict olduğu için Cascade kullanılmaz. Tarihçe kaydının silinmesi, teklif kaydının kalmasını gerektirir.
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trade_offer_id", unique = true, nullable = false)
    private TradeOffer tradeOffer; // Bağlı Olduğu Teklif

    // --- İLİŞKİLER (Çok-e-1) ---

    // TradeHistory -> User A
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_a_id", nullable = false)
    private User userA; // İşlemdeki 1. Kullanıcı

    // TradeHistory -> User B
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_b_id", nullable = false)
    private User userB; // İşlemdeki 2. Kullanıcı

    // --- ALANLAR ---

    @Column(name = "completion_date", updatable = false)
    private LocalDateTime completionDate = LocalDateTime.now(); // Tamamlanma Tarihi

    @Column(name = "final_value_credit_exchange", precision = 10, scale = 2)
    private Double finalValueCreditExchange; // Net Kredi Değişimi

    // --- İLİŞKİLER (1-e-Çok) ---

    // TradeHistory -> UserReviews
    // Takas geçmişi silinirse incelemeler de silinir.
    @OneToMany(mappedBy = "tradeHistory", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UserReview> reviews = new HashSet<>(); // Bu Takasa Ait İncelemeler

    // *Getter/Setter ve Constructor'lar eklenecektir.*
}
