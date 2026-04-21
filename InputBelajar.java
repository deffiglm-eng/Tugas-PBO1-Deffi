package PBO1;
import javax.swing.JOptionPane;

public class InputBelajar {
    public static void main(String[] args) {
        // Mengambil input dari user
        String pelajaran = JOptionPane.showInputDialog("Anda sedang belajar apa?");
        
        // Menampilkan hasil input ke dalam kotak pesan
        if (pelajaran != null) {
            JOptionPane.showMessageDialog(null, "Belajar " + pelajaran + " sangat mudah");
        }
    }
}