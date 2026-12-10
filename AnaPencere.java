package arayuz;

import bilesenler.ModernButon;
import bilesenler.Tema;
import bilesenler.YuvarlakPanel;
import model.Konteyner;
import servis.KontrolYardimcisi;
import servis.LimanServisi;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class AnaPencere extends JFrame {
// Liman işlemlerini yöneten servis nesnesi
private LimanServisi servis;

// Üstteki özet kartlar ve alttaki durum çubuğu
private JLabel lblKpiAdet, lblKpiKritik, lblKpiArdiye;
private JLabel lblDurum;

// Arama kutusu, hat filtresi ve konteyner tablosu
private JTextField txtArama;
private JComboBox<String> cmbHatFiltre;
private JTable tablo;
private DefaultTableModel tabloModeli;

// Seçilen konteynerin sağ paneldeki detay alanları
private JLabel lblSeciliKod, lblSeciliBeyanname, lblSeciliHat, lblSeciliGun, lblSeciliUcret, lblSeciliDurum;

public AnaPencere() {
this.servis = new LimanServisi();

// Pencere başlığını, boyutunu ve temel ayarlarını yapmayı sağlayan kodlar
setTitle("INT-PROG | Gümrük ve Konteyner Liman Otomasyonu");
setSize(1260, 740);
setMinimumSize(new Dimension(1080, 650));
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setLocationRelativeTo(null);
getContentPane().setBackground(Tema.ARKA_PLAN);
setLayout(new BorderLayout());

// Sol menüyü ve orta çalışma alanını pencereye yerleştirilir
add(gradyanSolMenuOlustur(), BorderLayout.WEST);
add(anaCalismaAlaniOlustur(), BorderLayout.CENTER);

// İlk açılışta verileri ekrana getiriyorum
verileriYenile();
}

private JPanel gradyanSolMenuOlustur() {
// Sol menüye dikey renk geçişi vermek için çizim metodunu özelleştiriyoruz bu kısımda
JPanel menu = new JPanel() {
@Override
protected void paintComponent(Graphics g) {
super.paintComponent(g);
Graphics2D g2 = (Graphics2D) g;
g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
GradientPaint gp = new GradientPaint(
0, 0, Tema.MENU_GRADYAN_UST,
0, getHeight(), Tema.MENU_GRADYAN_ALT
);
g2.setPaint(gp);
g2.fillRect(0, 0, getWidth(), getHeight());
}
};

menu.setPreferredSize(new Dimension(245, 0));
menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
menu.setBorder(new EmptyBorder(20, 18, 20, 18));

// Logo dosyasını boyutlandırıp menü üstüne ekliyorum
File logoDosyasi = new File("src/logo.png");
if (logoDosyasi.exists()) {
ImageIcon ikon = new ImageIcon(logoDosyasi.getAbsolutePath());
Image olcekli = ikon.getImage().getScaledInstance(145, 145, Image.SCALE_SMOOTH);
JLabel lblLogo = new JLabel(new ImageIcon(olcekli));
lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
menu.add(lblLogo);
menu.add(Box.createVerticalStrut(12));
}

// Uygulama adı ve alt başlık etiketleri
JLabel lblMarka = new JLabel("INT-PROG");
lblMarka.setFont(new Font("Segoe UI", Font.BOLD, 20));
lblMarka.setForeground(Tema.METIN_ANA);
lblMarka.setAlignmentX(Component.CENTER_ALIGNMENT);

JLabel lblAlt = new JLabel("GÜMRÜK & LİMAN SİSTEMİ");
lblAlt.setFont(new Font("Segoe UI", Font.BOLD, 11));
lblAlt.setForeground(Tema.MAVI_VURGU);
lblAlt.setAlignmentX(Component.CENTER_ALIGNMENT);

menu.add(lblMarka);
menu.add(Box.createVerticalStrut(2));
menu.add(lblAlt);
menu.add(Box.createVerticalStrut(24));

// Sol menüdeki ana işlem butonları
ModernButon btnEkle = menuButonu("+ Konteyner Girişi", Tema.ANA_YESIL, Tema.ANA_YESIL_HOVER);
btnEkle.addActionListener(e -> konteynerGirisPenceresi());

ModernButon btnScannerEkle = menuButonu("Scanner Satır Girişi", new Color(72, 56, 44), new Color(96, 74, 58));
btnScannerEkle.addActionListener(e -> scannerIleGirisPenceresi());

ModernButon btnGunIlerlet = menuButonu("1 Gün Saha İlerlet", new Color(54, 48, 44), new Color(76, 68, 62));
btnGunIlerlet.addActionListener(e -> {
servis.gunIlerlet();
verileriYenile();
durumYaz("Tüm konteynerler için bekleme süresi +1 gün güncellendi.");
});

ModernButon btnRapor = menuButonu("Gümrük Raporu (CSV)", new Color(38, 37, 41), new Color(56, 54, 60));
btnRapor.addActionListener(e -> csvKaydet());

menu.add(btnEkle);
menu.add(Box.createVerticalStrut(10));
menu.add(btnScannerEkle);
menu.add(Box.createVerticalStrut(10));
menu.add(btnGunIlerlet);
menu.add(Box.createVerticalStrut(18));
menu.add(btnRapor);

// Alt bilgilendirme notunu en alta almayı sağlıyoruz güzel durması için
menu.add(Box.createVerticalGlue());

JLabel lblNot = new JLabel("<html><div style='color:#b3a99e; font-size:11px;'>"
+ "<b>Operasyon Kuralı:</b><br>"
+ "• Yeşil / Sarı / Kırmızı Hat<br>"
+ "• 5+ gün: Gümrük Beklemede<br>"
+ "• 10+ gün: Kritik / Muayene"
+ "</div></html>");
lblNot.setAlignmentX(Component.CENTER_ALIGNMENT);
menu.add(lblNot);

return menu;
}

private ModernButon menuButonu(String metin, Color normal, Color hover) {
// Menü butonlarının genişliğini ve hizalamasını güzel gözükecek şekilde ayarlıyorum
ModernButon btn = new ModernButon(metin, normal, hover);
btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
btn.setAlignmentX(Component.CENTER_ALIGNMENT);
return btn;
}

private JPanel anaCalismaAlaniOlustur() {
JPanel panel = new JPanel(new BorderLayout(0, 14));
panel.setBackground(Tema.ARKA_PLAN);
panel.setBorder(new EmptyBorder(18, 20, 14, 20));

// Üst panel: başlık, arama/filtre kutuları ve özet kartları
JPanel ustPanel = new JPanel(new BorderLayout(0, 12));
ustPanel.setOpaque(false);

JPanel baslikSatiri = new JPanel(new BorderLayout());
baslikSatiri.setOpaque(false);

JLabel lblBaslik = new JLabel("Gümrük Beyanname ve Konteyner Saha Takibi");
lblBaslik.setFont(Tema.BASLIK_BUYUK);
lblBaslik.setForeground(Tema.METIN_ANA);
baslikSatiri.add(lblBaslik, BorderLayout.WEST);

// Kod/beyanname arama ve muayene hattı filtre alanı
JPanel filtreGrubu = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
filtreGrubu.setOpaque(false);

JLabel lblFiltreMetin = new JLabel("Kod / Beyanname:");
lblFiltreMetin.setFont(Tema.KALIN);
lblFiltreMetin.setForeground(Tema.METIN_IKINCIL);

txtArama = new JTextField(14);
txtArama.setFont(Tema.NORMAL);
txtArama.setBackground(Tema.KART_ARKA_PLAN);
txtArama.setForeground(Tema.METIN_ANA);
txtArama.setCaretColor(Tema.TURUNCU_UYARI);
txtArama.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createLineBorder(Tema.KART_KENARLIK, 1),
new EmptyBorder(5, 8, 5, 8)
));
txtArama.getDocument().addDocumentListener(new DocumentListener() {
public void insertUpdate(DocumentEvent e) { tabloyuYenile(); }
public void removeUpdate(DocumentEvent e) { tabloyuYenile(); }
public void changedUpdate(DocumentEvent e) { tabloyuYenile(); }
});

cmbHatFiltre = new JComboBox<>(new String[]{"Tüm Hatlar", "Yeşil Hat", "Sarı Hat", "Kırmızı Hat"});
cmbHatFiltre.setFont(Tema.NORMAL);
cmbHatFiltre.setBackground(Tema.KART_ARKA_PLAN);
cmbHatFiltre.setForeground(Tema.METIN_ANA);
cmbHatFiltre.addActionListener(e -> tabloyuYenile());

filtreGrubu.add(lblFiltreMetin);
filtreGrubu.add(txtArama);
filtreGrubu.add(cmbHatFiltre);

baslikSatiri.add(filtreGrubu, BorderLayout.EAST);
ustPanel.add(baslikSatiri, BorderLayout.NORTH);

// Üst özet kartları
JPanel kpiSatiri = new JPanel(new GridLayout(1, 3, 14, 0));
kpiSatiri.setOpaque(false);

lblKpiAdet = new JLabel("0");
lblKpiKritik = new JLabel("0");
lblKpiArdiye = new JLabel("0.0 TL");

kpiSatiri.add(ozetKart("SAHADAKİ KONTEYNER", lblKpiAdet, Tema.MAVI_VURGU));
kpiSatiri.add(ozetKart("KRİTİK / MUAYENE", lblKpiKritik, Tema.KIRMIZI_KRITIK));
kpiSatiri.add(ozetKart("TOPLAM ARDİYE TUTARI", lblKpiArdiye, Tema.TURUNCU_UYARI));

ustPanel.add(kpiSatiri, BorderLayout.CENTER);
panel.add(ustPanel, BorderLayout.NORTH);

// Orta bölüm: konteyner tablosu ve sağ işlem detay kartı
JPanel ortaPanel = new JPanel(new BorderLayout(14, 0));
ortaPanel.setOpaque(false);

YuvarlakPanel tabloKart = new YuvarlakPanel(14);
tabloKart.setBackground(Tema.KART_ARKA_PLAN);
tabloKart.setLayout(new BorderLayout());
tabloKart.setBorder(new EmptyBorder(10, 10, 10, 10));

String[] kolonlar = {"No", "Konteyner", "Beyanname", "Yük Türü", "Hat", "Saha", "Ağırlık", "Gün", "Ardiye", "Durum"};
tabloModeli = new DefaultTableModel(kolonlar, 0) {
@Override
public boolean isCellEditable(int row, int column) {
return false;
}
};

tablo = new JTable(tabloModeli);
tabloStili();
tablo.getSelectionModel().addListSelectionListener(e -> {
if (!e.getValueIsAdjusting()) {
seciliKartGuncelle();
}
});

JScrollPane sp = new JScrollPane(tablo);
sp.setBorder(BorderFactory.createEmptyBorder());
sp.getViewport().setBackground(Tema.KART_ARKA_PLAN);
tabloKart.add(sp, BorderLayout.CENTER);

ortaPanel.add(tabloKart, BorderLayout.CENTER);
ortaPanel.add(gumrukIslemKarti(), BorderLayout.EAST);

panel.add(ortaPanel, BorderLayout.CENTER);

// Alt durum çubuğu
lblDurum = new JLabel("Hazır.");
lblDurum.setFont(Tema.NORMAL);
lblDurum.setForeground(Tema.METIN_IKINCIL);
panel.add(lblDurum, BorderLayout.SOUTH);

return panel;
}

private YuvarlakPanel gumrukIslemKarti() {
// Seçilen konteynerin detay bilgilerini ve aksiyon butonlarını tutan sağ panel
YuvarlakPanel kart = new YuvarlakPanel(14);
kart.setBackground(Tema.KART_ARKA_PLAN);
kart.setPreferredSize(new Dimension(280, 0));
kart.setLayout(new BorderLayout(0, 10));
kart.setBorder(new EmptyBorder(16, 16, 16, 16));

JLabel baslik = new JLabel("GÜMRÜK İŞLEM DETAYI");
baslik.setFont(Tema.KALIN);
baslik.setForeground(Tema.MAVI_VURGU);
kart.add(baslik, BorderLayout.NORTH);

JPanel icerik = new JPanel();
icerik.setOpaque(false);
icerik.setLayout(new BoxLayout(icerik, BoxLayout.Y_AXIS));

lblSeciliKod = bilgiSatiri("Konteyner: Seçilmedi");
lblSeciliBeyanname = bilgiSatiri("Beyanname: -");
lblSeciliHat = bilgiSatiri("Muayene Hattı: -");
lblSeciliGun = bilgiSatiri("Bekleme Süresi: -");
lblSeciliUcret = bilgiSatiri("Ardiye Ücreti: -");
lblSeciliDurum = bilgiSatiri("Gümrük Durumu: -");
lblSeciliDurum.setFont(Tema.KALIN);

icerik.add(lblSeciliKod);
icerik.add(Box.createVerticalStrut(8));
icerik.add(lblSeciliBeyanname);
icerik.add(Box.createVerticalStrut(8));
icerik.add(lblSeciliHat);
icerik.add(Box.createVerticalStrut(8));
icerik.add(lblSeciliGun);
icerik.add(Box.createVerticalStrut(8));
icerik.add(lblSeciliUcret);
icerik.add(Box.createVerticalStrut(8));
icerik.add(lblSeciliDurum);

kart.add(icerik, BorderLayout.CENTER);

// Seçili konteyner için işlem butonları
JPanel aksiyonlar = new JPanel(new GridLayout(3, 1, 0, 8));
aksiyonlar.setOpaque(false);

ModernButon btnOnay = new ModernButon("Gümrük Çıkış Onayı", new Color(82, 118, 74), new Color(64, 96, 58));
btnOnay.addActionListener(e -> seciliCikisOnayi());

ModernButon btnArtir = new ModernButon("Seçiliye +1 Gün", Tema.ANA_YESIL, Tema.ANA_YESIL_HOVER);
btnArtir.addActionListener(e -> seciliGunArtir());

ModernButon btnSil = new ModernButon("Kaydı Sil", Tema.KIRMIZI_KRITIK, Tema.KIRMIZI_HOVER);
btnSil.addActionListener(e -> seciliSil());

aksiyonlar.add(btnOnay);
aksiyonlar.add(btnArtir);
aksiyonlar.add(btnSil);

kart.add(aksiyonlar, BorderLayout.SOUTH);
return kart;
}

private JLabel bilgiSatiri(String metin) {
JLabel lbl = new JLabel(metin);
lbl.setFont(Tema.NORMAL);
lbl.setForeground(Tema.METIN_ANA);
lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
return lbl;
}

private YuvarlakPanel ozetKart(String baslik, JLabel deger, Color renk) {
 YuvarlakPanel kart = new YuvarlakPanel(12);
kart.setBackground(Tema.KART_ARKA_PLAN);
kart.setLayout(new BorderLayout(0, 4));
kart.setBorder(new EmptyBorder(12, 16, 12, 16));

JLabel lblB = new JLabel(baslik);
lblB.setFont(new Font("Segoe UI", Font.BOLD, 11));
lblB.setForeground(Tema.METIN_IKINCIL);

deger.setFont(Tema.KPI_SAYI);
deger.setForeground(renk);

kart.add(lblB, BorderLayout.NORTH);
kart.add(deger, BorderLayout.CENTER);
return kart;
}

private void tabloStili() {
// Tablo görünümünü, satır yüksekliğini ve seçili satır renklerini ayarlıyoruz
tablo.setBackground(Tema.KART_ARKA_PLAN);
tablo.setForeground(Tema.METIN_ANA);
tablo.setFont(Tema.NORMAL);
tablo.setRowHeight(35);
tablo.setGridColor(Tema.KART_KENARLIK);
tablo.setSelectionBackground(new Color(96, 62, 34));
tablo.setSelectionForeground(Tema.METIN_ANA);
tablo.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

JTableHeader th = tablo.getTableHeader();
th.setBackground(new Color(42, 39, 36));
th.setForeground(Tema.METIN_ANA);
th.setFont(Tema.KALIN);
th.setPreferredSize(new Dimension(0, 38));
th.setReorderingAllowed(false);

// Hücre dolgusunu ve durum sütunundaki renkleri ayarlıyorum
DefaultTableCellRenderer hucre = new DefaultTableCellRenderer() {
@Override
public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
setBorder(new EmptyBorder(0, 8, 0, 8));
if (!isSelected) {
c.setBackground(row % 2 == 0 ? Tema.KART_ARKA_PLAN : new Color(27, 26, 29));
}
c.setForeground(Tema.METIN_ANA);
setFont(Tema.NORMAL);

String s = value != null ? value.toString() : "";
if (column == 9) {
setFont(Tema.KALIN);
if ("Çıkış Onaylı".equals(s)) c.setForeground(new Color(145, 196, 134));
else if ("Kritik / Muayene".equals(s)) c.setForeground(new Color(228, 116, 102));
else if ("Gümrük Beklemede".equals(s)) c.setForeground(Tema.TURUNCU_UYARI);
else c.setForeground(Tema.MAVI_VURGU);
}
return c;
}
};

for (int i = 0; i < tablo.getColumnCount(); i++) {
tablo.getColumnModel().getColumn(i).setCellRenderer(hucre);
}

// Sütun genişliklerini içeriklere göre düzenliyorum
tablo.getColumnModel().getColumn(0).setPreferredWidth(42);
tablo.getColumnModel().getColumn(1).setPreferredWidth(105);
tablo.getColumnModel().getColumn(2).setPreferredWidth(110);
tablo.getColumnModel().getColumn(3).setPreferredWidth(105);
tablo.getColumnModel().getColumn(4).setPreferredWidth(95);
tablo.getColumnModel().getColumn(5).setPreferredWidth(80);
tablo.getColumnModel().getColumn(6).setPreferredWidth(90);
tablo.getColumnModel().getColumn(7).setPreferredWidth(65);
tablo.getColumnModel().getColumn(8).setPreferredWidth(115);
tablo.getColumnModel().getColumn(9).setPreferredWidth(165);
}

private int seciliListeIndeksi() {
// Filtre uygulanmış olsa bile tablodaki No sütunundan asıl dizi indeksini buluyorum
int satir = tablo.getSelectedRow();
if (satir == -1 || satir >= tabloModeli.getRowCount()) {
return -1;
}
Object noDegeri = tabloModeli.getValueAt(satir, 0);
if (noDegeri == null) {
return -1;
}
 try {
int gercekIndex = Integer.parseInt(noDegeri.toString()) - 1;
if (gercekIndex >= 0 && gercekIndex < servis.adet) {
return gercekIndex;
}
} catch (NumberFormatException ignored) {
}
return -1;
}

private void verileriYenile() {
// Özet kartları, tabloyu ve seçili detay panelini güncelliyorum
lblKpiAdet.setText(String.valueOf(servis.adet));
lblKpiKritik.setText(String.valueOf(servis.kritikSayisi()));
lblKpiArdiye.setText(servis.toplamArdiye() + " TL");
tabloyuYenile();
seciliKartGuncelle();
}

private void tabloyuYenile() {
int secili = tablo.getSelectedRow();
tabloModeli.setRowCount(0);
String ara = txtArama.getText().trim().toLowerCase();
String hat = (String) cmbHatFiltre.getSelectedItem();

for (int i = 0; i < servis.adet; i++) {
Konteyner k = servis.liste[i];
boolean metinUygun = k.kod.toLowerCase().contains(ara) || k.beyannameNo.toLowerCase().contains(ara);
boolean hatUygun = "Tüm Hatlar".equals(hat) || (hat != null && hat.equals(k.muayeneHatti));

if (metinUygun && hatUygun) {
tabloModeli.addRow(new Object[]{
i + 1,
k.kod,
k.beyannameNo,
k.yukTuru,
k.muayeneHatti,
k.sahaNo + ". Saha",
k.agirlik + " Ton",
k.beklemeGunu + " Gün",
k.ardiyeUcreti + " TL",
k.gumrukDurumu
});
}
}

if (secili >= 0 && secili < tablo.getRowCount()) {
tablo.setRowSelectionInterval(secili, secili);
}
}

private void seciliKartGuncelle() {
int index = seciliListeIndeksi();
if (index == -1) {
lblSeciliKod.setText("Konteyner: Seçilmedi");
lblSeciliBeyanname.setText("Beyanname: -");
lblSeciliHat.setText("Muayene Hattı: -");
lblSeciliGun.setText("Bekleme Süresi: -");
lblSeciliUcret.setText("Ardiye Ücreti: -");
lblSeciliDurum.setText("Gümrük Durumu: -");
lblSeciliDurum.setForeground(Tema.METIN_ANA);
return;
}

Konteyner k = servis.liste[index];
lblSeciliKod.setText("Konteyner: " + k.kod + " (" + k.sahaNo + ". Saha)");
lblSeciliBeyanname.setText("Beyanname: " + k.beyannameNo);
lblSeciliHat.setText("Muayene Hattı: " + k.muayeneHatti);
lblSeciliGun.setText("Bekleme Süresi: " + k.beklemeGunu + " Gün (" + k.agirlik + " Ton)");
lblSeciliUcret.setText("Ardiye Ücreti: " + k.ardiyeUcreti + " TL");
lblSeciliDurum.setText("Gümrük Durumu: " + k.gumrukDurumu);

if ("Çıkış Onaylı".equals(k.gumrukDurumu)) lblSeciliDurum.setForeground(new Color(145, 196, 134));
else if ("Kritik / Muayene".equals(k.gumrukDurumu)) lblSeciliDurum.setForeground(new Color(228, 116, 102));
else if ("Gümrük Beklemede".equals(k.gumrukDurumu)) lblSeciliDurum.setForeground(Tema.TURUNCU_UYARI);
else lblSeciliDurum.setForeground(Tema.MAVI_VURGU);
}

private void konteynerGirisPenceresi() {
// Kullanıcıdan konteyner bilgilerini alıp KontrolYardimcisi ile doğrulayarak ekliyorum
String kodGirdi = JOptionPane.showInputDialog(this, "Konteyner Kodu:", "CNT-104");
if (kodGirdi == null) return;

String beyannameGirdi = JOptionPane.showInputDialog(this, "Beyanname No:", "BYN-8910");
if (beyannameGirdi == null) return;

String[] turler = {"Standart", "Soğutmalı", "Ağır Yük"};
String tur = (String) JOptionPane.showInputDialog(this, "Yük Türü:", "Tür", JOptionPane.PLAIN_MESSAGE, null, turler, turler[0]);
if (tur == null) return;

String[] hatlar = {"Yeşil Hat", "Sarı Hat", "Kırmızı Hat"};
String hat = (String) JOptionPane.showInputDialog(this, "Muayene Hattı:", "Hat", JOptionPane.PLAIN_MESSAGE, null, hatlar, hatlar[0]);
if (hat == null) return;

String sahaGirdi = JOptionPane.showInputDialog(this, "Saha No (1-10):", "1");
if (sahaGirdi == null) return;

String agirlikGirdi = JOptionPane.showInputDialog(this, "Ağırlık (Ton):", "16.0");
if (agirlikGirdi == null) return;

String gunGirdi = JOptionPane.showInputDialog(this, "Bekleme Günü:", "1");
if (gunGirdi == null) return;

try {
String kod = KontrolYardimcisi.kodKontrol(kodGirdi, servis);
String beyanname = KontrolYardimcisi.beyannameKontrol(beyannameGirdi);
int saha = KontrolYardimcisi.sahaKontrol(sahaGirdi);
double agirlik = KontrolYardimcisi.agirlikKontrol(agirlikGirdi);
int gun = KontrolYardimcisi.gunKontrol(gunGirdi);

servis.ekle(new Konteyner(kod, beyanname, tur, hat, saha, agirlik, gun));
verileriYenile();
durumYaz(kod + " sisteme eklendi.");
} catch (IllegalArgumentException | IllegalStateException ex) {
JOptionPane.showMessageDialog(this, ex.getMessage(), "Uyarı", JOptionPane.WARNING_MESSAGE);

}}

private void scannerIleGirisPenceresi() {
// Tek satır scanner girdisini KontrolYardimcisi üzerinden çözüp sisteme ekliyorum
String ornek = "CNT-105 BYN-8999 Standart Sarı Hat 2 20.0 3";
String satir = JOptionPane.showInputDialog(
this,
"Format: Kod Beyanname Tur Hat Saha Agirlik Gun",
ornek
);
if (satir != null) {
try {
Konteyner yeni = KontrolYardimcisi.scannerSatiriniCoz(satir, servis);
servis.ekle(yeni);
verileriYenile();
 durumYaz("Scanner satırı okundu ve " + yeni.kod + " eklendi.");
} catch (IllegalArgumentException | IllegalStateException ex) {
JOptionPane.showMessageDialog(this, ex.getMessage(), "Uyarı", JOptionPane.WARNING_MESSAGE);

}}}

private void seciliCikisOnayi() {
int index = seciliListeIndeksi();
if (index == -1) {
JOptionPane.showMessageDialog(this, "Lütfen önce bir konteyner seçin.", "Seçim Yok", JOptionPane.INFORMATION_MESSAGE);
return;
}
Konteyner k = servis.liste[index];
k.gumrukDurumu = "Çıkış Onaylı";
verileriYenile();
durumYaz(k.kod + " için gümrük çıkış onayı verildi.");
}

private void seciliGunArtir() {
int index = seciliListeIndeksi();
if (index == -1) {
JOptionPane.showMessageDialog(this, "Lütfen önce bir konteyner seçin.", "Seçim Yok", JOptionPane.INFORMATION_MESSAGE);
return;
}
Konteyner k = servis.liste[index];
k.beklemeGunu = k.beklemeGunu + 1;
k.hesapla();
verileriYenile();
durumYaz(k.kod + " bekleme süresi +1 gün artırıldı.");
}

private void seciliSil() {
int index = seciliListeIndeksi();
if (index == -1) {
JOptionPane.showMessageDialog(this, "Lütfen önce bir konteyner seçin.", "Seçim Yok", JOptionPane.INFORMATION_MESSAGE);
return;
}
String kod = servis.liste[index].kod;
int onay = JOptionPane.showConfirmDialog(this, kod + " kaydını silmek istiyor musunuz?", "Onay", JOptionPane.YES_NO_OPTION);
if (onay == JOptionPane.YES_OPTION) {
servis.sil(index);
 verileriYenile();
durumYaz(kod + " silindi.");

}}

private void csvKaydet() {
// Mevcut konteyner listesini CSV dosyasıyla dışa aktarmayı sağlayan kısım
JFileChooser fc = new JFileChooser();
fc.setSelectedFile(new File("Gumruk_Konteyner_Raporu.csv"));
fc.setFileFilter(new FileNameExtensionFilter("CSV Dosyaları (*.csv)", "csv"));

if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
File f = fc.getSelectedFile();
if (!f.getName().toLowerCase().endsWith(".csv")) {
f = new File(f.getAbsolutePath() + ".csv");
}
try (FileWriter fw = new FileWriter(f)) {
fw.write("No,Konteyner,Beyanname,YukTuru,Hat,Saha,Agirlik,BeklemeGun,ArdiyeUcreti,Durum\n");
for (int i = 0; i < servis.adet; i++) {
Konteyner k = servis.liste[i];
fw.write((i + 1) + "," + k.kod + "," + k.beyannameNo + "," + k.yukTuru + ","
+ k.muayeneHatti + "," + k.sahaNo + "," + k.agirlik + ","
+ k.beklemeGunu + "," + k.ardiyeUcreti + "," + k.gumrukDurumu + "\n");
}
durumYaz("Rapor kaydedildi: " + f.getName());
} catch (IOException ex) {
JOptionPane.showMessageDialog(this, "Yazma hatası: " + ex.getMessage(), "Hata", JOptionPane.ERROR_MESSAGE);
}}}
private void durumYaz(String mesaj) {
        lblDurum.setText("Durum: " + mesaj);
    }
}