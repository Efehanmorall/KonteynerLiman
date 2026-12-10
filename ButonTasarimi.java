package Tasarımlar;

import bilesenler.Tema;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ButonTasarimi extends JButton {
// Butonun normal, üzerine gelince ve anlık çizilen renkleri
private Color normalRenk;
private Color hoverRenk;
private Color aktifRenk;

// Köşeleri yuvarlatmak için yarıçap değeri
private int koseYaricapi = 14;

public ButonTasarimi(String metin, Color normalRenk, Color hoverRenk) {
super(metin);
this.normalRenk = normalRenk;
this.hoverRenk = hoverRenk;
this.aktifRenk = normalRenk;

setForeground(Tema.METIN_ANA);
setFont(new Font("Segoe UI", Font.BOLD, 13));
setPreferredSize(new Dimension(180, 42));

// Varsayılan buton çizimini kapatıp kendi yuvarlak çizimimi kullanıyorum
setFocusPainted(false);
setBorderPainted(false);
setContentAreaFilled(false);

// Fare üzerine gelince el işareti çıksın diye ekliyorum
setCursor(new Cursor(Cursor.HAND_CURSOR));

// Fare giriş çıkışında rengi değiştirip butonu yeniden çiziyorum
addMouseListener(new MouseAdapter() {
@Override
public void mouseEntered(MouseEvent e) {
aktifRenk = hoverRenk;
repaint();
}

@Override
public void mouseExited(MouseEvent e) {
aktifRenk = normalRenk;
repaint();
}
});}

@Override
protected void paintComponent(Graphics g) {
// Köşeleri yuvarlatılmış buton gövdesini çizip metni üstüne yazdırıyorum
Graphics2D g2 = (Graphics2D) g.create();
g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

g2.setColor(aktifRenk);
g2.fillRoundRect(0, 0, getWidth(), getHeight(), koseYaricapi, koseYaricapi);

g2.dispose();
super.paintComponent(g);
}

public static void main(String[] args) {
SwingUtilities.invokeLater(() -> {
// Butonları denemek için basit bir pencere açıyorum
JFrame pencere = new JFrame("3. Özel Buton Tasarımı");
pencere.setSize(460, 220);
pencere.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
pencere.setLocationRelativeTo(null);
pencere.getContentPane().setBackground(Tema.ARKA_PLAN);
pencere.setLayout(new FlowLayout(FlowLayout.CENTER, 16, 25));

ButonTasarimi btnEkle = new ButonTasarimi("+ Yeni Kayıt", Tema.ANA_YESIL, Tema.ANA_YESIL_HOVER);
ButonTasarimi btnGuncelle = new ButonTasarimi("Verileri Güncelle", Tema.MAVI_VURGU, Tema.MAVI_HOVER);
ButonTasarimi btnGun = new ButonTasarimi("+1 Gün İlerlet", Tema.TURUNCU_UYARI, Tema.TURUNCU_HOVER);
ButonTasarimi btnSil = new ButonTasarimi("Kaydı Sil", Tema.KIRMIZI_KRITIK, Tema.KIRMIZI_HOVER);

pencere.add(btnEkle);
pencere.add(btnGuncelle);
pencere.add(btnGun);
pencere.add(btnSil);

pencere.setVisible(true);
});

}}