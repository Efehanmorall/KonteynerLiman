package Tasarımlar;

import bilesenler.Tema;
import javax.swing.*;
import java.awt.*;

public class ArkaPlanTasarimi extends JPanel {
// Gradyan geçişin üst ve alt renkleri
private Color ustRenk;
private Color altRenk;

public ArkaPlanTasarimi(Color ustRenk, Color altRenk) {
// Dışarıdan gelen üst ve alt renkleri saklıyorum
this.ustRenk = ustRenk;
this.altRenk = altRenk;
}

@Override
protected void paintComponent(Graphics g) {
super.paintComponent(g);
Graphics2D g2 = (Graphics2D) g.create();

// Renk geçişi yumuşak görünsün diye kalite ayarını açıyorum
g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

// Üstten alta doğru gradyan çizip panel alanını dolduruyorum
GradientPaint gradyan = new GradientPaint(0, 0, ustRenk, 0, getHeight(), altRenk);
g2.setPaint(gradyan);
g2.fillRect(0, 0, getWidth(), getHeight());
g2.dispose();
}

public static void main(String[] args) {
SwingUtilities.invokeLater(() -> {
// Arka plan tasarımını tek başına denemek için pencere açıyorum
JFrame pencere = new JFrame("1. Arka Plan Tasarımı");
pencere.setSize(650, 400);
pencere.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
pencere.setLocationRelativeTo(null);

ArkaPlanTasarimi arkaPlan = new ArkaPlanTasarimi(
Tema.MENU_GRADYAN_UST,
Tema.MENU_GRADYAN_ALT
);
arkaPlan.setLayout(new GridBagLayout());

JLabel lblBilgi = new JLabel("Özel Gradyan Arka Plan Tasarımı");
lblBilgi.setForeground(Tema.METIN_ANA);
lblBilgi.setFont(new Font("Segoe UI", Font.BOLD, 20));
arkaPlan.add(lblBilgi);

pencere.setContentPane(arkaPlan);
pencere.setVisible(true);
});
}
}