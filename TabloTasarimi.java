package Tasarımlar;

import bilesenler.Tema;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class TabloTasarimi extends JTable {
public TabloTasarimi(DefaultTableModel model) {
super(model);

// Tablo zemin, yazı, satır yüksekliği ve seçim renklerini ayarlamamızı sağlayan kısım
setBackground(Tema.KART_ARKA_PLAN);
setForeground(Tema.METIN_ANA);
setFont(new Font("Segoe UI", Font.PLAIN, 13));
setRowHeight(36);
setShowVerticalLines(false);
setGridColor(Tema.KART_KENARLIK);
setSelectionBackground(new Color(96, 62, 34));
setSelectionForeground(Tema.METIN_ANA);

// tabloda ki üst sütun başlıklarının görünümünü düzenleyebilmek için gerekli bloklar
JTableHeader baslik = getTableHeader();
baslik.setBackground(new Color(42, 39, 36));
baslik.setForeground(Tema.METIN_ANA);
baslik.setFont(new Font("Segoe UI", Font.BOLD, 13));
baslik.setPreferredSize(new Dimension(0, 38));

// hücrelerin iç boşluğu, satır rengi ve durum sütunu renklendirmesi için gerekli kodlar
setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
@Override
public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
setBorder(new EmptyBorder(0, 12, 0, 12));

// Satırları birbirinden ayırmak için iki tonlu zemin kullanıyorum
if (!isSelected) {
c.setBackground(row % 2 == 0 ? Tema.KART_ARKA_PLAN : new Color(27, 26, 29));
}
c.setForeground(Tema.METIN_ANA);
setFont(new Font("Segoe UI", Font.PLAIN, 13));

// Durum sütununa göre yazıyı kalın yapıp renklendiriyorum
String metin = value != null ? value.toString() : "";
int durumSutunu = table.getColumnCount() > 9 ? 9 : 3;
if (column == durumSutunu) {
setFont(new Font("Segoe UI", Font.BOLD, 13));
if ("Çıkış Onaylı".equals(metin)) c.setForeground(new Color(145, 196, 134));
else if ("Kritik / Muayene".equals(metin)) c.setForeground(new Color(228, 116, 102));
else if ("Gümrük Beklemede".equals(metin)) c.setForeground(Tema.TURUNCU_UYARI);
else c.setForeground(Tema.MAVI_VURGU);
}
return c;
}
});
}

public static void main(String[] args) {
SwingUtilities.invokeLater(() -> {
// Tabloyu tek başına test etmek için pencere oluşturuyorum
JFrame pencere = new JFrame("5. Özel Tablo Tasarımı");
pencere.setSize(680, 280);
pencere.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
pencere.setLocationRelativeTo(null);
pencere.getContentPane().setBackground(Tema.ARKA_PLAN);

String[] sutunlar = {"No", "Konteyner", "Beyanname", "Durum"};
DefaultTableModel model = new DefaultTableModel(sutunlar, 0);
model.addRow(new Object[]{1, "CNT-101", "BYN-8841", "Sahada"});
model.addRow(new Object[]{2, "CNT-102", "BYN-8859", "Gümrük Beklemede"});
model.addRow(new Object[]{3, "CNT-103", "BYN-8890", "Kritik / Muayene"});
model.addRow(new Object[]{4, "CNT-104", "BYN-8910", "Çıkış Onaylı"});

TabloTasarimi tablo = new TabloTasarimi(model);
JScrollPane kaydirma = new JScrollPane(tablo);
kaydirma.setBorder(new EmptyBorder(20, 20, 20, 20));
kaydirma.getViewport().setBackground(Tema.KART_ARKA_PLAN);
kaydirma.setBackground(Tema.ARKA_PLAN);

pencere.add(kaydirma);
pencere.setVisible(true);
});
}
}