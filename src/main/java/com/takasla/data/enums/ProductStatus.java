package com.takasla.data.enums;
// Ürün Durumu
public enum ProductStatus {
    LISTED, // Takasa açık
    PENDING_TRADE, // Teklif kabul edildi, işlem bekleniyor
    TRADED, // Başarıyla takas edildi
    ARCHIVED // Kaldırıldı
}
