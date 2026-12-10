package Tasarımlar;

import bilesenler.Tema;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class KartPanelTasarimi extends JPanel {
// Köşe yuvarlama yarıçapı ile kart iç ve kenarlık renkleri
private int koseYaricapi;
private Color kartRengi;
private Color kenarlikRengi;

public KartPanelTasarimi(int koseYaricapi, Color kartRengi, Color kenarlikRengi) {
// Kart görünüm değerlerini saklayıp köşelerin düzgün çıkması için paneli şeffaf yapıyorum
this.koseYaricapi = koseYaricapi;
this.kartRengi = kartRengi;
this.kenarlikRengi = kenarlikRengi;
setOpaque(false);
}

@Override
protected void paintComponent(Graphics g) {
Graphics2D g2 = (Graphics2D) g.create();

// Köşeler dişli görünmesin diye kenar yumuşatma açıyorum
g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

// Kartın iç dolgusunu çiziyorum
g2.setColor(kartRengi);
g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, koseYaricapi, koseYaricapi);

// Kartın dış kenarlığını çiziyorum
if (kenarlikRengi != null) {
g2.setColor(kenarlikRengi);
g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, koseYaricapi, koseYaricapi);
}

g2.dispose();
super.paintComponent(g);
}

public static void main(String[] args) {
SwingUtilities.invokeLater(() -> {
// Kartları tek başına görmek için deneme penceresi oluşturuyorum
JFrame pencere = new JFrame("2. Yuvarlak Kart Tasarımı");
pencere.setSize(680, 230);
pencere.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
pencere.setLocationRelativeTo(null);
pencere.getContentPane().setBackground(Tema.ARKA_PLAN);

JPanel kapsayici = new JPanel(new GridLayout(1, 3, 16, 0));
kapsayici.setOpaque(false);
kapsayici.setBorder(new EmptyBorder(30, 30, 30, 30));

String[] basliklar = {"SAHADAKİ KONTEYNER", "KRİTİK / MUAYENE", "TOPLAM ARDİYE"};
String[] degerler = {"3", "1", "17500.0 TL"};
Color[] renkler = {Tema.MAVI_VURGU, Tema.KIRMIZI_KRITIK, Tema.TURUNCU_UYARI};

for (int i = 0; i < 3; i++) {
KartPanelTasarimi kart = new KartPanelTasarimi(18, Tema.KART_ARKA_PLAN, Tema.KART_KENARLIK);
kart.setLayout(new BorderLayout(0, 8));
kart.setBorder(new EmptyBorder(16, 20, 16, 20));

JLabel lblBaslik = new JLabel(basliklar[i]);
lblBaslik.setForeground(Tema.METIN_IKINCIL);
lblBaslik.setFont(new Font("Segoe UI", Font.BOLD, 12));

JLabel lblDeger = new JLabel(degerler[i]);
lblDeger.setForeground(renkler[i]);
lblDeger.setFont(new Font("Segoe UI", Font.BOLD, 28));

kart.add(lblBaslik, BorderLayout.NORTH);
kart.add(lblDeger, BorderLayout.CENTER);
kapsayici.add(kart);
}

pencere.add(kapsayici);
pencere.setVisible(true);
});
}}