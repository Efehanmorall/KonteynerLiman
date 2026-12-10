# KonteynerLiman — Gümrük Beyanname ve Konteyner Saha Takip Otomasyonu

**T.C. Doğuş Üniversitesi** | Meslek Yüksekokulu – Bilgisayar Programcılığı Programı  
**Ders:** Nesne Tabanlı Programlama  
**Öğretim Görevlisi:** Öğr. Gör. Hasan BALCI  
**Teslim Tarihi:** 20.12.2026

---

## Proje Özeti ve Amacı
**KonteynerLiman**, liman ve gümrük sahalarına giriş yapan konteynerlerin yük tiplerine (*Standart*, *Soğutmalı*, *Ağır Yük*), muayene hatlarına (*Yeşil Hat*, *Sarı Hat*, *Kırmızı Hat*), ağırlıklarına ve bekleme sürelerine göre otomatik ardiye ve gümrük durumu takibini sağlayan **Java Swing** tabanlı masaüstü operasyon otomasyonudur.

### Çözdüğü Problemler ve Yenilikçi Yönü
* **Dinamik Ardiye ve Durum Otomasyonu:** Konteyner bekleme günü ilerletildiğinde (`+1 Gün` veya toplu saha ilerletme) günlük ücret, 25 ton üzeri ağır yük farkı ve kritik muayene eşikleri (5+ gün *Gümrük Beklemede*, 10+ gün veya *Kırmızı Hat* durumunda *Kritik / Muayene*) otomatik hesaplanır.
* **Hızlı Operasyon Girişi (Form + Scanner Satır Ayrıştırma):** Klasik tek tek form girişine ek olarak, saha operatörlerinin barkod/okuyucu formatındaki tek satır verilerini (`CNT-105 BYN-8999 Standart Sarı Hat 2 20.0 3`) iki kelimelik tür ve hat isimlerini bozmadan doğrulayıp sisteme aktaran akıllı satır çözümleyici içerir.
* **Anlık Filtreleme ve Raporlama:** Konteyner kodu/beyanname araması, muayene hattı filtresi, üst özet (KPI) kartları ve tek tıkla **CSV** gümrük raporu dışa aktarımı sunar.

---

## Proje Mimari ve Paket Yapısı

```text
KonteynerLiman/
└── src/
    ├── Main.java                       # Uygulama giriş noktası (SwingUtilities.invokeLater)
    ├── logo.png                        # Kurumsal uygulama logosu
    ├── proje ss.png                    # Uygulama ekran görüntüsü
    ├── arayuz/
    │   └── AnaPencere.java             # Ana operasyon ekranı, filtreleme, detay paneli ve CSV dışa aktarma
    ├── bilesenler/
    │   ├── Tema.java                   # Ortak renk paleti ve yazı tipi sabitleri
    │   ├── ModernButon.java            # Hover efektli, yuvarlatılmış özel buton bileşeni
    │   └── YuvarlakPanel.java          # Köşeleri yuvarlatılmış özel kart ve tablo kapsayıcı paneli
    ├── model/
    │   └── Konteyner.java              # Konteyner varlık sınıfı, ardiye ücreti ve gümrük durumu iş kuralları
    ├── servis/
    │   ├── LimanServisi.java           # Saha dizisi yönetimi, ekleme, silme, gün ilerletme ve KPI hesapları
    │   └── KontrolYardimcisi.java      # Veri doğrulama, try-catch tip dönüşümleri ve scanner satır çözümleyici
    └── Tasarımlar/
        ├── ArkaPlanTasarimi.java       # Gradyan arka plan çizim bileşeni
        ├── ButonTasarimi.java          # Özel yuvarlak buton tasarım bileşeni
        ├── KartPanelTasarimi.java      # Özet (KPI) kart tasarım bileşeni
        ├── MetinKutusuTasarimi.java    # Odaklanma (focus) kenarlık efektli metin kutusu bileşeni
        └── TabloTasarimi.java          # Çift tonlu satır ve durum renklendirmeli özel tablo bileşeni
