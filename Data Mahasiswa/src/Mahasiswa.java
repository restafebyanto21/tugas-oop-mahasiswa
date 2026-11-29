public class Mahasiswa {
    // Semua atribut private (enkapsulasi)
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    // Constructor: menginisialisasi data mahasiswa
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        setIpk(ipk); // lewat setter agar ikut divalidasi
    }

    // Getter
    public String getNama() { return nama; }
    public String getNim() { return nim; }
    public String getJurusan() { return jurusan; }
    public double getIpk() { return ipk; }

    // Setter IPK dengan validasi rentang 0.00 - 4.00
    public void setIpk(double ipk) {
        if (ipk >= 0.0 && ipk <= 4.0) {
            this.ipk = ipk;
        } else {
            System.out.println("IPK tidak valid! Harus antara 0.00 - 4.00.");
        }
    }

    // Method updateIpk: memperbarui IPK mahasiswa
    public void updateIpk(double ipkBaru) {
        if (ipkBaru >= 0.0 && ipkBaru <= 4.0) {
            setIpk(ipkBaru);
            System.out.println("IPK berhasil diperbarui.");
        } else {
            System.out.println("Update gagal! IPK harus antara 0.00 - 4.00.");
        }
    }

    // Method cekKelulusan: IPK >= 3.00 Lulus, selain itu Belum Lulus
    public void cekKelulusan() {
        if (ipk >= 3.00) {
            System.out.println("Status  : Lulus");
        } else {
            System.out.println("Status  : Belum Lulus");
        }
    }

    // Method hitungPredikat: menentukan predikat akademik berdasarkan IPK
    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (ipk >= 3.50) {
            return "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }

    // Method tampilkanInfo: menampilkan data mahasiswa beserta predikat
    public void tampilkanInfo() {
        System.out.println("Nama    : " + nama);
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("IPK     : " + ipk);
        System.out.println("Predikat: " + hitungPredikat());
    }
}