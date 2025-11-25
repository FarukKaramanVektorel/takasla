package com.takasla.data.model;

// ==========================================
// 6.1. KULLANICI İNCELEMESİ (USER_REVIEWS) ENTITY
// ==========================================

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

// Kullanıcı İncelemesi
@Entity
@Table(name = "user_reviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = {"id"})
public class UserReview { // Kullanıcı İncelemesi

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Birincil Anahtar

    // --- İLİŞKİLER (Çok-e-1) ---

    // UserReview -> TradeHistory
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trade_history_id", nullable = false)
    private TradeHistory tradeHistory; // İlişkili Takas Geçmişi

    // Reviewer -> User (İncelemeyi Yapan)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewer_id", nullable = false)
    private User reviewer; // İncelemeyi Yapan Kullanıcı

    // Reviewee -> User (İncelemeyi Alan)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewee_id", nullable = false)
    private User reviewee; // İncelemeyi Alan Kullanıcı

    // --- ALANLAR ---

    @Column(nullable = false)
    private Integer rating; // Puan (1-5 arası)

    @Column(columnDefinition = "TEXT")
    private String comment; // Yorum

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now(); // Oluşturulma Zamanı

    // *Getter/Setter ve Constructor'lar eklenecektir.*
}