package com.takasla.data.model;

// ==========================================
// 2. KULLANICI (USER) ENTITY
// ==========================================

import com.takasla.data.enums.UserRole;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

// Kullanıcı
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = {"id"})
public class User { // Kullanıcı

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Birincil Anahtar

    @Column(unique = true, nullable = false)
    private String username; // Kullanıcı Adı

    @Column(unique = true, nullable = false)
    private String email; // E-posta

    @Column(name = "password_hash", nullable = false)
    private String passwordHash; // Şifre (Hashlenmiş)

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role = UserRole.USER; // Rol (Enum)

    @Column(name = "is_active")
    private Boolean isActive = true; // Aktif Mi?

    // Para birimi/kredi gibi hassas veriler için Double yerine BigDecimal kullanımı daha güvenlidir.
    @Column(name = "trade_credit", nullable = false, precision = 10, scale = 2)
    private Double tradeCredit = 0.0; // Takas Puanı/Bakiyesi

    @Column(name = "created_at", updatable = false) // Oluşturulduktan sonra güncellenmemeli
    private LocalDateTime createdAt = LocalDateTime.now(); // Oluşturulma Zamanı

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now(); // Güncellenme Zamanı

    // --- İLİŞKİLER (Relationships) ---

    // 1. User <-> Profile (1-e-1)
    // Güvenli: Kullanıcı silindiğinde Profil silinir.
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Profile profile; // Profil Bilgileri

    // 2. User -> Products (1-e-Çok) - Sahip olduğu ürünler
    // Güvenli: Kullanıcı silindiğinde ürünleri de silinir.
    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Product> products = new HashSet<>(); // Listelenen Ürünler

    // 3. User -> TradeOffers (Teklif Yapan) (1-e-Çok)
    // Güvenli: Teklif yapan silinirse, yaptığı teklifler de silinir.
    @OneToMany(mappedBy = "offerer", cascade = CascadeType.REMOVE)
    private Set<TradeOffer> offersMade = new HashSet<>(); // Yaptığı Teklifler

    // 4. User -> TradeOffers (Teklif Alan) (1-e-Çok)
    // Güvenli: Ürün sahibi (Teklif alan) silinirse, kendisine yapılan teklifler de silinir.
    @OneToMany(mappedBy = "recipient", cascade = CascadeType.REMOVE)
    private Set<TradeOffer> offersReceived = new HashSet<>(); // Aldığı Teklifler

    // 5. User -> UserInteractions (1-e-Çok) - Etkileşimler
    // Güvenli: Kullanıcı silinirse etkileşim geçmişi de silinir.
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UserInteraction> interactions = new HashSet<>(); // Kullanıcı Etkileşimleri

    // 6. User -> TradeHistory (User A ve User B)
    // Güvenli: Tarihçe kayıtları (user_a_id) için silme kısıtlaması (delete: restrict) gereklidir, bu nedenle Cascade kullanılmaz.
    @OneToMany(mappedBy = "userA")
    private Set<TradeHistory> historyAsUserA = new HashSet<>(); // A kullanıcısı olduğu takas geçmişi

    @OneToMany(mappedBy = "userB")
    private Set<TradeHistory> historyAsUserB = new HashSet<>(); // B kullanıcısı olduğu takas geçmişi

    // 7. User -> UserReviews (Reviewer ve Reviewee)
    @OneToMany(mappedBy = "reviewer")
    private Set<UserReview> reviewsMade = new HashSet<>(); // Yaptığı incelemeler

    @OneToMany(mappedBy = "reviewee")
    private Set<UserReview> reviewsReceived = new HashSet<>(); // Aldığı incelemeler

    // --- Yardımcı Metotlar (Helper Methods) ---
    // İlişki senkronizasyonu için kullanılır (modern JPA pratiği)
    public void setProfile(Profile profile) {
        if (profile == null) {
            if (this.profile != null) {
                this.profile.setUser(null);
            }
        } else {
            profile.setUser(this);
        }
        this.profile = profile;
    }


}