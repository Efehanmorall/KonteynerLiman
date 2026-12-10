import arayuz.AnaPencere;
import javax.swing.SwingUtilities;

public class Main {
public static void main(String[] args) {

SwingUtilities.invokeLater(() -> {      // Arayüzü başlatıp ana pencereyi ekrana getirmemizi sağlıyor
AnaPencere pencere = new AnaPencere();
pencere.setVisible(true);
});
}}