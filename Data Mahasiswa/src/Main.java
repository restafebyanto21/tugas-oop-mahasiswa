public class Main {
    public static void main(String[] args) {
        // Array berisi 5 objek Mahasiswa dengan data berbeda
        Mahasiswa[] daftar = new Mahasiswa[5];
        daftar[0] = new Mahasiswa("Rizky Maulana", "290101", "Teknik Industri", 3.82);
        daftar[1] = new Mahasiswa("Salsabila Nur", "290102", "Sistem Informasi", 3.55);
        daftar[2] = new Mahasiswa("Fajar Nugroho", "290103", "Computer Science", 3.20);
        daftar[3] = new Mahasiswa("Maya Putri", "290104", "Teknik Elektronika", 2.70);
        daftar[4] = new Mahasiswa("Hendra Saputra", "290105", "Manajemen", 3.00);

        // Loop untuk menampilkan seluruh data mahasiswa
        System.out.println("=== DATA MAHASISWA EDUTECH ===");
        for (Mahasiswa m : daftar) {
            m.tampilkanInfo();
            System.out.println("-----------------------------");
        }
    }
}