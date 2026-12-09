# KonteynerLiman — Liman & Gümrük Sahası Konteyner Takip Otomasyonu

Doğuş Üniversitesi Meslek Yüksekokulu – Bilgisayar Programcılığı Programı **Nesne Tabanlı Programlama** dersi kapsamında geliştirilen Java Swing tabanlı masaüstü takip ve operasyon yönetim otomasyonudur.

## Proje Amacı
Liman ve gümrük sahalarına giriş yapan konteynerlerin yük tiplerine (Standart, Soğutmalı, Ağır Yük), bekleme sürelerine ve saha kurallarına göre kayıt altına alınmasını, ardiye/durum takibinin düzenli yürütülmesini sağlar.

## Proje Mimari Yapısı
- `model`: Konteyner varlık sınıfı ve kapsüllenmiş veri alanları (`Konteyner.java`)
- `servis`: İş kuralları, ardiye/durum hesaplamaları ve liste yönetimi (`LimanServisi.java`)
- `arayuz`: Java Swing tabanlı kullanıcı arayüzü bileşenleri (`AnaPencere.java`)

## Geliştirme Yol Haritası
- [x] Proje mimarisi ve GitHub deposu kurulumu
- [ ] Çekirdek model, servis ve temel arayüz prototipi (%40–60 Ara Sunum)
- [ ] Gelişmiş filtreleme, hata kontrolleri ve final teslim paketlemesi (20.12.2026)

## Proje Ekibi
- **Efehan Moral** — Proje Yöneticisi, Çekirdek Mimari, GitHub & LinkedIn Süreci
- **Nisa Çiloğlu** — Arayüz (GUI) Tasarımı ve Dokümantasyon
- **Yiğit Eymen Menekşe** — Servis Entegrasyonu, Hata Yönetimi (`try-catch`) ve Test

## Yapay Zekâ ve Geliştirici Araçları Kullanımı
Projenin tasarım prototipleme, mimari planlama ve dokümantasyon süreçlerinde üretken yapay zekâ araçlarından destekleyici asistan olarak yararlanılmıştır.
