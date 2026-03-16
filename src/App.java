import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = input.nextInt();

        // 1. Deklarasi Array
        int[] nilaiMahasiswa = new int[jumlah];

        // 2. Perulangan untuk Input Nilai
        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            int tempNilai = input.nextInt();

            // 3. Perbandingan (Validation)
            if (tempNilai < 0 || tempNilai > 100) {
                System.out.println("Nilai tidak valid! Masukkan antara 0-100.");
                i--; // Mengulang input untuk indeks yang sama
            } else {
                nilaiMahasiswa[i] = tempNilai;
            }
        }

        // --- KERJAKAN LOGIKA DI BAWAH INI ---
        // 4. Hitung Rata-rata, Tertinggi, Terendah
        double totalNilai = 0;
        int NilaiTinggi = nilaiMahasiswa[0];
        int NilaiRendah = nilaiMahasiswa[0];
        int JumlahLulus = 0;

        for (int nilai : nilaiMahasiswa) {

            totalNilai += nilai;

            if (nilai > NilaiTinggi)
                NilaiTinggi = nilai;

            if (nilai < NilaiRendah)
                NilaiRendah = nilai;

            if (nilai >= 75)
                JumlahLulus++;
        }

        double NilaiRata = totalNilai / jumlah;

        int AtasRata = 0;

        for (int nilai : nilaiMahasiswa) {
            if (nilai > NilaiRata)
                AtasRata++;
        }

        System.out.println("\nStatus Mahasiswa:");

        for (int i = 0; i < jumlah; i++) {

            String status;

            if (nilaiMahasiswa[i] >= 75) {
                status = "Lulus";
            } else {
                status = "Tidak Lulus";
            }

            System.out.println("Mahasiswa ke-" + (i+1) + " : " + nilaiMahasiswa[i] + " (" + status + ")");
        }

         // 5. Tampilkan Hasil dan Status Kelulusan
        System.out.printf("\nNilai Rata-rata : %.2f\n", NilaiRata);
        System.out.println("Nilai Tertinggi : " + NilaiTinggi);
        System.out.println("Nilai Terendah  : " + NilaiRendah);
        System.out.println("Jumlah Mahasiswa Lulus : " + JumlahLulus);
        System.out.println("Jumlah Mahasiswa di Atas Rata-rata : " + AtasRata);

        input.close();
    }
}

        

