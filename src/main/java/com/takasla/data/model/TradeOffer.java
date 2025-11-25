package com.takasla.data.model;

// ==========================================
// 5.1. TAKAS TEKLİFİ (TRADE_OFFERS) ENTITY
// ==========================================

import com.takasla.data.converter.LongArrayConverter;
import com.takasla.data.enums.OfferStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
// LongArrayConverter'ın tanımlı olduğu varsayılmıştır.

// Takas Teklifi
@Entity
@Table(name = "trade_offers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = {"id"})
public class TradeOffer { // Takas Teklifi

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Birincil Anahtar

    // --- İLİŞKİLER (Çok-e-1) ---

    // TradeOffer -> Product (Talep Edilen Ürün)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "requested_product_id", nullable = false)
    private Product requestedProduct; // Teklif Yapılan Ürün

    // TradeOffer -> User (Teklif Yapan)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "offerer_id", nullable = false)
    private User offerer; // Teklifi Yapan Kullanıcı

    // TradeOffer -> User (Teklif Alan/Ürün Sahibi)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recipient_id", nullable = false)
    private User recipient; // Teklifi Alan Kullanıcı

    // --- ALANLAR ---

    // Teklif Edilen Ürün ID'lerinin listesi (Teklif birden fazla ürün içerebilir)
    @Convert(converter = LongArrayConverter.class) // Varsayımsal Converter
    @Column(name = "offered_product_ids", columnDefinition = "TEXT")
    private Set<Long> offeredProductIds = new HashSet<>(); // Teklif Edilen Ürün ID'leri

    @Column(name = "offered_credit", precision = 10, scale = 2)
    private Double offeredCredit = 0.0; // Teklif Edilen Ek Puan/Kredi

    private String message; // Mesaj

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OfferStatus status = OfferStatus.PENDING; // Durum

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now(); // Oluşturulma Zamanı

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now(); // Güncellenme Zamanı

    // --- İLİŞKİLER (1-e-1) ---

    // TradeOffer -> TradeHistory
    // Teklif kabul edildiğinde oluşan geçmiş kaydı. Teklif silinirse geçmiş de silinmeli (ALL/orphanRemoval).
    @OneToOne(mappedBy = "tradeOffer", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private TradeHistory history; // Takas Geçmişi Kaydı

    // *Getter/Setter ve Constructor'lar eklenecektir.*
}
