# Görev Dağılımı ve Yapılan İşler — KonteynerLiman

**T.C. Doğuş Üniversitesi** | Meslek Yüksekokulu – Bilgisayar Programcılığı Programı  
**Ders:** Nesne Tabanlı Programlama  
**Öğretim Görevlisi:** Öğr. Gör. Hasan BALCI  
**Teslim Tarihi:** 20.12.2026

---

## Ekip ve Görev Dağılımı Tablosu

| Ekip Üyesi | Üstlenilen Roller | Yapılan İşler ve Sorumluluklar |
| :--- | :--- | :--- |
| **Efehan Moral** *(Grup Başkanı)* | Proje Yöneticisi, Ana Ekran & Entegrasyon, Kurumsal Kimlik, GitHub & LinkedIn Süreci | • Proje fikrinin ve saha/ardiye işleyiş mantığının kurgulanması<br>• Uygulama giriş noktası (`src/Main.java`) ve kurumsal logonun (`src/logo.png`) hazırlanması<br>• Ana ekranın (`arayuz/AnaPencere.java`) kurulması; kod/beyanname arama, muayene hattı filtreleme, sağ detay paneli aksiyonları (çıkış onayı, `+1 gün`, silme) ve `CSV` rapor çıktısının bağlanması<br>• `KontrolYardimcisi` entegrasyonu, seçili satır–gerçek kayıt indeksi eşleştirmesi ve ortak test/GitHub/LinkedIn sürecinin yürütülmesi |
| **Nisa Çiloğlu** | Arayüz Bileşenleri & Tasarım Özelleştirme, Model & Servis Mantığı, Dokümantasyon & Sunum | • Özel arayüz bileşenlerinin (`bilesenler/Tema.java`, `ModernButon.java`, `YuvarlakPanel.java`) ve hazır tasarım sınıflarının (`Tasarımlar/*`) projeye uygun renk/tema ve görünüm düzenlemeleriyle özelleştirilmesi<br>• Konteyner varlık sınıfı (`model/Konteyner.java`) ile ardiye ücreti ve gümrük durumu kurallarının uygulanması<br>• Saha dizisi yönetimi (`servis/LimanServisi.java`) ile ekleme, silme, toplu `+1 gün` ilerletme, kritik sayımı ve toplam ardiye hesaplarının düzenlenmesi<br>• Ortak test süreci, sunum hazırlığı ve dokümantasyon desteği |
| **Yiğit Eymen Menekşe** | Veri Doğrulama & Hata Yönetimi (`try-catch`), Satır Ayrıştırma & Test | • Kullanıcı girdilerinin denetlenmesi (`servis/KontrolYardimcisi.java`): boş alan, konteyner kodu format/uzunluk/mükerrer kayıt, beyanname numarası, saha (`1–10`), ağırlık (`0–40 ton`) ve bekleme günü (`0–365 gün`) kontrolleri<br>• `IllegalArgumentException` ve `NumberFormatException` yakalama yapılarıyla hatalı/boş girişlerde programın çökmesinin önlenmesi<br>• `servis != null` güvenliği ve iki kelimelik tür/hat ifadelerini destekleyen `scannerSatiriniCoz` metodunun entegrasyonu ile doğrulama testleri |

---

## Ortak Çalışma ve Süreç Notları
* **Ortak Test ve Entegrasyon:** Yeni kayıt ekleme, scanner satır girişi, arama/filtreleme, kayıt silme, `+1 gün` ilerletme, gümrük çıkış onayı ve `CSV` dışa aktarma akışları ekipçe birlikte test edilerek doğrulanmıştır.
* **Çalışma Disiplini:** Çakışmaları önlemek ve sorumlulukları netleştirmek için paket bazlı görev ayrımı uygulanmış, %70 ara sunum sürümü tamamlandıktan sonra kalan geliştirmeler 20.12.2026 final teslimine kadar planlanmıştır.
