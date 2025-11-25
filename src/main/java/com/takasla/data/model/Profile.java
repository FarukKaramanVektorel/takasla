package com.takasla.data.model;

// ==========================================
// 2. PROFİL (PROFILE) ENTITY
// ==========================================

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

// Profil
@Entity
@Table(name = "profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = {"id"})
public class Profile { // Profil

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Birincil Anahtar

    // Profile <-> User (1-e-1)
    // Bağlayıcı taraf (Foreign Key burada tutulur)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user; // Bağlı Olduğu Kullanıcı

    @Column(name = "first_name")
    private String firstName; // Ad

    @Column(name = "last_name")
    private String lastName; // Soyad

    @Column(columnDefinition = "TEXT")
    private String bio; // Biyografi

    @Column(name = "avatar_url")
    private String avatarUrl; // Avatar URL

    private String location; // Konum

    @Column(name = "success_trade_count")
    private Integer successTradeCount = 0; // Başarılı Takas Sayısı

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now(); // Güncellenme Zamanı


}
