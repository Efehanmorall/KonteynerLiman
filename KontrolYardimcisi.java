package servis;

import model.Konteyner;

public class KontrolYardimcisi {
    // Girilen bilgileri kontrol eden metotları bu sınıfa yazdım, hata varsa mesajla birlikte fırlatıyorum

    public static String bosKontrol(String metin, String alanAdi) {
        // Alan boş bırakıldıysa hata verdim
        if (metin == null || metin.trim().isEmpty()) {
            throw new IllegalArgumentException(alanAdi + " boş bırakılamaz.");
        }
        return metin.trim();
    }

    public static String kodKontrol(String kod, LimanServisi servis) {
        // Kodun boş, boşluklu, virgüllü veya çok kısa/uzun olmasını engelledim
        kod = bosKontrol(kod, "Konteyner kodu").toUpperCase();

        if (kod.contains(" ")) {
            throw new IllegalArgumentException("Konteyner kodunda boşluk olamaz. (Örnek: CNT-104)");
        }
        if (kod.contains(",")) {
            throw new IllegalArgumentException("Konteyner kodunda virgül kullanılamaz.");
        }
        if (kod.length() < 4 || kod.length() > 15) {
            throw new IllegalArgumentException("Konteyner kodu 4 ile 15 karakter arasında olmalı.");
        }

        // Aynı kod daha önce eklendiyse hata verdim
        if (servis != null) { // servis null gelirse hata vermesin diye bunu da araya ekledim
            for (int i = 0; i < servis.adet; i++) {
                if (servis.liste[i].kod.equalsIgnoreCase(kod)) {
                    throw new IllegalArgumentException(kod + " kodlu konteyner zaten sistemde kayıtlı.");
                }
            }
        }
        return kod;
    }

    public static String beyannameKontrol(String beyanname) {
        // Beyanname no boş, boşluklu veya virgüllü olamaz
        beyanname = bosKontrol(beyanname, "Beyanname no").toUpperCase();

        if (beyanname.contains(" ") || beyanname.contains(",")) {
            throw new IllegalArgumentException("Beyanname no içinde boşluk veya virgül olamaz. (Örnek: BYN-8910)");
        }
        return beyanname;
    }

    public static int tamSayiyaCevir(String metin, String alanAdi) {
        // Girilen metni tam sayıya çevirdim, çevrilemezse catch ile yakaladım
        metin = bosKontrol(metin, alanAdi);
        try {
            return Integer.parseInt(metin);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(alanAdi + " için tam sayı girmelisiniz. (Girilen: " + metin + ")");
        }
    }

    public static double ondalikSayiyaCevir(String metin, String alanAdi) {
        // Girilen metni ondalıklı sayıya çevirdim, 16,5 gibi virgüllü yazılırsa da kabul ettim
        metin = bosKontrol(metin, alanAdi).replace(',', '.');
        try {
            return Double.parseDouble(metin);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(alanAdi + " için sayı girmelisiniz. (Girilen: " + metin + ")");
        }
    }

    public static int sahaKontrol(String metin) {
        // Saha no 1 ile 10 arasında olmalı
        int saha = tamSayiyaCevir(metin, "Saha no");
        if (saha < 1 || saha > 10) {
            throw new IllegalArgumentException("Saha no 1 ile 10 arasında olmalı.");
        }
        return saha;
    }

    public static double agirlikKontrol(String metin) {
        // Ağırlık 0'dan büyük, en fazla 40 ton olmalı
        double agirlik = ondalikSayiyaCevir(metin, "Ağırlık");
        if (agirlik <= 0) {
            throw new IllegalArgumentException("Ağırlık 0'dan büyük olmalı.");
        }
        if (agirlik > 40) {
            throw new IllegalArgumentException("Ağırlık en fazla 40 ton olabilir.");
        }
        return agirlik;
    }

    public static int gunKontrol(String metin) {
        // Bekleme günü 0 ile 365 arasında olmalı
        int gun = tamSayiyaCevir(metin, "Bekleme günü");
        if (gun < 0) {
            throw new IllegalArgumentException("Bekleme günü negatif olamaz.");
        }
        if (gun > 365) {
            throw new IllegalArgumentException("Bekleme günü en fazla 365 olabilir.");
        }
        return gun;
    }

    public static Konteyner scannerSatiriniCoz(String satir, LimanServisi servis) {
        // Scanner satırında iki kelimelik tür/hat girince sıra kayıyordu, burada onu da toparladım
        String temizSatir = bosKontrol(satir, "Scanner satırı").trim().replaceAll("\\s+", " ");
        String[] parcalar = temizSatir.split(" ");

        if (parcalar.length < 2) {
            throw new IllegalArgumentException("En az konteyner kodu ve beyanname no girmelisiniz.");
        }

        String kod = kodKontrol(parcalar[0], servis);
        String beyanname = beyannameKontrol(parcalar[1]);

        String tur = "Standart";
        String hat = "Yeşil Hat";
        int idx = 2;

        // Son 3 alanı saha, ağırlık ve gün kabul edip aradaki yük türü ile hattı ayırdım
        int kalanSonAlan = 3;
        if (idx < parcalar.length - kalanSonAlan) {
            if (idx + 1 < parcalar.length - kalanSonAlan && "Ağır".equalsIgnoreCase(parcalar[idx]) && "Yük".equalsIgnoreCase(parcalar[idx + 1])) {
                tur = "Ağır Yük";
                idx += 2;
            } else {
                tur = parcalar[idx];
                idx += 1;
            }
        }

        if (idx < parcalar.length - kalanSonAlan) {
            if (idx + 1 < parcalar.length - kalanSonAlan
                    && ("Yeşil".equalsIgnoreCase(parcalar[idx]) || "Sarı".equalsIgnoreCase(parcalar[idx]) || "Kırmızı".equalsIgnoreCase(parcalar[idx]))
                    && "Hat".equalsIgnoreCase(parcalar[idx + 1])) {
                hat = parcalar[idx].substring(0, 1).toUpperCase() + parcalar[idx].substring(1).toLowerCase() + " Hat";
                idx += 2;
            } else {
                hat = parcalar[idx];
                idx += 1;
            }
        }

        String sahaMetin = idx < parcalar.length ? parcalar[idx++] : "1";
        String agirlikMetin = idx < parcalar.length ? parcalar[idx++] : "15.0";
        String gunMetin = idx < parcalar.length ? parcalar[idx] : "1";

        int saha = sahaKontrol(sahaMetin);
        double agirlik = agirlikKontrol(agirlikMetin);
        int gun = gunKontrol(gunMetin);

        return new Konteyner(kod, beyanname, tur, hat, saha, agirlik, gun);
    }
}