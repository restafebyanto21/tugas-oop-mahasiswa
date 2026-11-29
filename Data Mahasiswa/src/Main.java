import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US); // agar desimal memakai titik (3.20)

        // Array berisi 5 objek Mahasiswa
        Mahasiswa[] daftar = new Mahasiswa[5];
        daftar[0] = new Mahasiswa("Rizky Maulana", "290101", "Teknik Industri", 3.82);
        daftar[1] = new Mahasiswa("Salsabila Nur", "290102", "Sistem Informasi", 3.55);
        daftar[2] = new Mahasiswa("Fajar Nugroho", "290103", "Computer Science", 3.20);
        daftar[3] = new Mahasiswa("Maya Putri", "290104", "Teknik Elektronika", 2.70);
        daftar[4] = new Mahasiswa("Hendra Saputra", "290105", "Manajemen", 3.00);

        // Loop untuk menampilkan seluruh data, predikat, dan status
        System.out.println("=== DATA MAHASISWA SEBELUM UPDATE ===");
        for (Mahasiswa m : daftar) {
            m.tampilkanInfo();
            m.cekKelulusan();
            System.out.println("-----------------------------");
        }

        // Input pengguna: pilih mahasiswa berdasarkan NIM
        System.out.print("\nMasukkan NIM mahasiswa yang akan diupdate: ");
        String nimCari = input.nextLine();

        // Mencari mahasiswa dengan loop (memakai getter)
        Mahasiswa target = null;
        for (Mahasiswa m : daftar) {
            if (m.getNim().equals(nimCari)) {
                target = m;
                break;
            }
        }

        if (target == null) {
            System.out.println("Mahasiswa dengan NIM " + nimCari + " tidak ditemukan.");
        } else {
            System.out.print("Masukkan IPK baru: ");
            double ipkBaru = input.nextDouble();
            target.updateIpk(ipkBaru);

            // Tampilkan kembali data, predikat, dan status setelah update
            System.out.println("\n=== DATA SETELAH UPDATE ===");
            target.tampilkanInfo();
            target.cekKelulusan();
        }

        input.close();
    }
}