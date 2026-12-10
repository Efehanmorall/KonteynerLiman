package model;

public class Konteyner {
// Konteynerin temel bilgilerini ve gümrük/ardiye durumunu tutan alanlar
public String kod;
public String beyannameNo;
public String yukTuru;
public String muayeneHatti;
public int sahaNo;
public double agirlik;
public int beklemeGunu;
public double ardiyeUcreti;
public String gumrukDurumu;

public Konteyner(String kod, String beyannameNo, String yukTuru, String muayeneHatti, int sahaNo, double agirlik, int beklemeGunu) {
// Yeni konteyner kaydı açılırken alanları doldurup ilk ardiye ve durum hesabını yapıyoruz
this.kod = kod;
this.beyannameNo = beyannameNo;
this.yukTuru = yukTuru;
this.muayeneHatti = muayeneHatti;
this.sahaNo = sahaNo;
this.agirlik = agirlik;
this.beklemeGunu = Math.max(0, beklemeGunu);
this.gumrukDurumu = "Sahada";
hesapla();
}

public void hesapla() {
// Yük türüne göre günlük baz ardiye ücretini belirliyoruz
double gunlukUcret = 450;
if ("Soğutmalı".equals(yukTuru)) {
gunlukUcret = 750;
} else if ("Ağır Yük".equals(yukTuru)) {
gunlukUcret = 900;
}

// 25 ton üzerindeki yüklerde günlük ek ağırlık farkı ekliyoruz
if (agirlik > 25) {
gunlukUcret += 200;
}

ardiyeUcreti = gunlukUcret * beklemeGunu;

// Çıkış onayı verilmemişse bekleme günü ve muayene hattına göre gümrük durumunu güncelliyoruz
if (!"Çıkış Onaylı".equals(gumrukDurumu)) {
if (beklemeGunu >= 10 || "Kırmızı Hat".equals(muayeneHatti)) {
gumrukDurumu = "Kritik / Muayene";
} else if (beklemeGunu >= 5 || "Sarı Hat".equals(muayeneHatti)) {
gumrukDurumu = "Gümrük Beklemede";
} else {
gumrukDurumu = "Sahada";

}}}}