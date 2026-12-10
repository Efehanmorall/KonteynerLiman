package servis;

import model.Konteyner;

public class LimanServisi {
// Konteyner kayıtlarını tutmak için dizi ve mevcut kayıt sayacı
public Konteyner[] liste = new Konteyner[50];
public int adet = 0;

public LimanServisi() {
// İlk açılışta ekran boş durmasın diye örnek konteyner kayıtlarını ekliyorum
ekle(new Konteyner("CNT-101", "BYN-8841", "Standart", "Yeşil Hat", 1, 18.5, 2));
ekle(new Konteyner("CNT-102", "BYN-8859", "Soğutmalı", "Sarı Hat", 2, 22.0, 6));
ekle(new Konteyner("CNT-103", "BYN-8890", "Ağır Yük", "Kırmızı Hat", 4, 28.4, 11));
}

public void ekle(Konteyner k) {
// Kapasite dolmadıysa yeni konteyneri sıradaki yere ekliyorum
if (k == null) {
throw new IllegalArgumentException("Eklenecek konteyner bilgisi boş olamaz.");
}
if (adet >= liste.length) {
throw new IllegalStateException("Liman saha kapasitesi (" + liste.length + ") dolu.");
}
liste[adet] = k;
adet++;
}

public void sil(int index) {
// Silinen kaydın arkasındakileri sola kaydırıp son elemanı temizliyorum
if (index >= 0 && index < adet) {
for (int i = index; i < adet - 1; i++) {
liste[i] = liste[i + 1];
}
liste[adet - 1] = null;
adet--;
}
}

public void gunIlerlet() {
// Tüm konteynerlerin bekleme gününü 1 artırıp ardiye ve durumlarını yeniden hesaplıyorum
for (int i = 0; i < adet; i++) {
liste[i].beklemeGunu = liste[i].beklemeGunu + 1;
liste[i].hesapla();
}
}

public int kritikSayisi() {
// Durumu kritik veya muayene olan konteynerleri sayıyorum
int sayac = 0;
for (int i = 0; i < adet; i++) {
if ("Kritik / Muayene".equals(liste[i].gumrukDurumu)) {
sayac++;
}
}
return sayac;
}

public double toplamArdiye() {
// Listedeki tüm konteynerlerin toplam ardiye ücretini hesaplıyorum
double toplam = 0;
for (int i = 0; i < adet; i++) {
toplam = toplam + liste[i].ardiyeUcreti;
}
return toplam;

}}