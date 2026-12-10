package Tasarımlar;

import bilesenler.Tema;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class MetinKutusuTasarimi extends JTextField {
// Kutuya odaklanılmadığında ve odaklanıldığında kullanılacak kenarlık renkleri
private Color pasifKenarlik = Tema.KART_KENARLIK;
private Color aktifKenarlik = Tema.TURUNCU_UYARI;

public MetinKutusuTasarimi(int sutunSayisi) {
super(sutunSayisi);

// Metin kutusu zemin, yazı ve imleç renklerini temaya göre ayarlıyorum
setBackground(Tema.KART_ARKA_PLAN);
setForeground(Tema.METIN_ANA);
setCaretColor(Tema.TURUNCU_UYARI);
setFont(new Font("Segoe UI", Font.PLAIN, 14));

kenarlikAyarla(pasifKenarlik);

// Kutuya girip çıkınca kenarlık rengini değiştiriyorum
addFocusListener(new FocusAdapter() {
@Override
public void focusGained(FocusEvent e) {
kenarlikAyarla(aktifKenarlik);
}

@Override
public void focusLost(FocusEvent e) {
kenarlikAyarla(pasifKenarlik);
}
});
}

private void kenarlikAyarla(Color renk) {
// Dışta ince çerçeve, içte de yazı kenara yapışmasın diye boşluk bırakıyorum
setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createLineBorder(renk, 1),
new EmptyBorder(8, 12, 8, 12)
));
}

public static void main(String[] args) {
SwingUtilities.invokeLater(() -> {
// Metin kutusunu test etmek için küçük bir pencere açıyorum
JFrame pencere = new JFrame("4. Modern Metin Kutusu Tasarımı");
pencere.setSize(420, 220);
pencere.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
pencere.setLocationRelativeTo(null);
pencere.getContentPane().setBackground(Tema.ARKA_PLAN);
pencere.setLayout(new GridLayout(4, 1, 8, 8));
((JPanel) pencere.getContentPane()).setBorder(new EmptyBorder(20, 30, 20, 30));

JLabel lbl1 = new JLabel("Konteyner Kodu:");
lbl1.setForeground(Tema.METIN_IKINCIL);
lbl1.setFont(new Font("Segoe UI", Font.BOLD, 12));

JLabel lbl2 = new JLabel("Beyanname No:");
lbl2.setForeground(Tema.METIN_IKINCIL);
lbl2.setFont(new Font("Segoe UI", Font.BOLD, 12));

pencere.add(lbl1);
pencere.add(new MetinKutusuTasarimi(20));
pencere.add(lbl2);
pencere.add(new MetinKutusuTasarimi(20));

pencere.setVisible(true);
});
}
}