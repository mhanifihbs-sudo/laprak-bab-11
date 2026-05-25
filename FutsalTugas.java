import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Pemain {
    int tinggi;
    int berat;

    public Pemain(int tinggi, int berat) {
        this.tinggi = tinggi;
        this.berat = berat;
    }

    @Override
    public String toString() {
        return "T=" + tinggi + "cm, B=" + berat + "kg";
    }
}

public class FutsalTugas {

    public static void main(String[] args) {
        // 2a. Implementasikan ArrayList untuk menyimpan data Tim A dan Tim B terpisah
        List<Pemain> timA = new ArrayList<>();
        List<Pemain> timB = new ArrayList<>();

        // Input Data Tim A
        timA.add(new Pemain(168, 50));
        timA.add(new Pemain(170, 60));
        timA.add(new Pemain(165, 56));
        timA.add(new Pemain(168, 55));
        timA.add(new Pemain(172, 60));
        timA.add(new Pemain(170, 70));
        timA.add(new Pemain(169, 66));
        timA.add(new Pemain(165, 56));
        timA.add(new Pemain(171, 72));
        timA.add(new Pemain(166, 56));

        // Input Data Tim B
        timB.add(new Pemain(170, 66));
        timB.add(new Pemain(167, 60));
        timB.add(new Pemain(165, 59));
        timB.add(new Pemain(166, 58));
        timB.add(new Pemain(168, 58));
        timB.add(new Pemain(175, 71));
        timB.add(new Pemain(172, 68));
        timB.add(new Pemain(171, 68));
        timB.add(new Pemain(168, 65));
        timB.add(new Pemain(169, 60));

        System.out.println("========== JAWABAN TUGAS 1 ==========");

        // 1a. Urutkan berdasarkan Tinggi Badan (Ascending & Descending)
        System.out.println("\n--- 1a. Sorting Berdasarkan Tinggi Badan ---");
        List<Pemain> timATinggiAsc = new ArrayList<>(timA);
        timATinggiAsc.sort(Comparator.comparingInt(p -> p.tinggi));
        System.out.println("Tim A (Tinggi Ascending): " + timATinggiAsc);

        List<Pemain> timATinggiDesc = new ArrayList<>(timA);
        timATinggiDesc.sort((p1, p2) -> Integer.compare(p2.tinggi, p1.tinggi));
        System.out.println("Tim A (Tinggi Descending): " + timATinggiDesc);

        // 1b. Urutkan berdasarkan Berat Badan (Ascending & Descending)
        System.out.println("\n--- 1b. Sorting Berdasarkan Berat Badan ---");
        List<Pemain> timABeratAsc = new ArrayList<>(timA);
        timABeratAsc.sort(Comparator.comparingInt(p -> p.berat));
        System.out.println("Tim A (Berat Ascending): " + timABeratAsc);

        List<Pemain> timABeratDesc = new ArrayList<>(timA);
        timABeratDesc.sort((p1, p2) -> Integer.compare(p2.berat, p1.berat));
        System.out.println("Tim A (Berat Descending): " + timABeratDesc);

        // 1c. Cari nilai maksimum dan minimum Tinggi & Berat dari masing-masing tim
        System.out.println("\n--- 1c. Nilai Maksimum dan Minimum ---");
        // Karena list sudah disorting di atas, kita bisa ambil elemen pertama dan terakhir
        System.out.println("Tim A - Tinggi: Min = " + timATinggiAsc.get(0).tinggi + "cm, Max = " + timATinggiDesc.get(0).tinggi + "cm");
        System.out.println("Tim A - Berat: Min = " + timABeratAsc.get(0).berat + "kg, Max = " + timABeratDesc.get(0).berat + "kg");
        
        // Sorting cepat untuk Tim B untuk mencari Min Max
        List<Pemain> timBSortedTinggi = new ArrayList<>(timB);
        timBSortedTinggi.sort(Comparator.comparingInt(p -> p.tinggi));
        List<Pemain> timBSortedBerat = new ArrayList<>(timB);
        timBSortedBerat.sort(Comparator.comparingInt(p -> p.berat));
        
        System.out.println("Tim B - Tinggi: Min = " + timBSortedTinggi.get(0).tinggi + "cm, Max = " + timBSortedTinggi.get(timBSortedTinggi.size()-1).tinggi + "cm");
        System.out.println("Tim B - Berat: Min = " + timBSortedBerat.get(0).berat + "kg, Max = " + timBSortedBerat.get(timBSortedBerat.size()-1).berat + "kg");

        // 1d. Copy seluruh anggota Tim B ke Tim C yang baru dibentuk
        System.out.println("\n--- 1d. Copy Tim B ke Tim C ---");
        List<Pemain> timC = new ArrayList<>(timB);
        System.out.println("Tim C berhasil dibuat dengan isi: " + timC);


        System.out.println("\n========== JAWABAN TUGAS 2 ==========");
        // Catatan: Binary Search membutuhkan array/list yang sudah TERURUT (Sorted).

        // 2b. Dari Tim B, cari jumlah pemain berukuran 168 cm dan 160 cm (Binary Search)
        System.out.println("\n--- 2b. Binary Search Tinggi Tim B ---");
        // Pastikan Tim B terurut berdasarkan tinggi sebelum binary search
        List<Pemain> timBForSearchTinggi = new ArrayList<>(timB);
        timBForSearchTinggi.sort(Comparator.comparingInt(p -> p.tinggi));
        
        System.out.println("Jumlah pemain Tim B tinggi 168 cm: " + hitungDenganBinarySearch(timBForSearchTinggi, 168, "tinggi"));
        System.out.println("Jumlah pemain Tim B tinggi 160 cm: " + hitungDenganBinarySearch(timBForSearchTinggi, 160, "tinggi"));

        // 2c. Dari Tim A, cari jumlah pemain dengan berat badan 56 kg dan 53 kg (Binary Search)
        System.out.println("\n--- 2c. Binary Search Berat Tim A ---");
        // Pastikan Tim A terurut berdasarkan berat sebelum binary search
        List<Pemain> timAForSearchBerat = new ArrayList<>(timA);
        timAForSearchBerat.sort(Comparator.comparingInt(p -> p.berat));

        System.out.println("Jumlah pemain Tim A berat 56 kg: " + hitungDenganBinarySearch(timAForSearchBerat, 56, "berat"));
        System.out.println("Jumlah pemain Tim A berat 53 kg: " + hitungDenganBinarySearch(timAForSearchBerat, 53, "berat"));

        // 2d. Apakah pemain di Tim A ada yang memiliki tinggi/berat yang sama dengan Tim B?
        System.out.println("\n--- 2d. Kecocokan Pemain Tim A dan Tim B ---");
        boolean adaYangSama = false;
        for (int i = 0; i < timA.size(); i++) {
            for (int j = 0; j < timB.size(); j++) {
                Pemain pA = timA.get(i);
                Pemain pB = timB.get(j);
                if (pA.tinggi == pB.tinggi || pA.berat == pB.berat) {
                    adaYangSama = true;
                    System.out.println("Kecocokan ditemukan: Pemain Tim A ke-" + (i+1) + " " + pA + " cocok atributnya dengan Pemain Tim B ke-" + (j+1) + " " + pB);
                }
            }
        }
        if (!adaYangSama) {
            System.out.println("Tidak ada pemain di Tim A yang tinggi atau beratnya persis sama dengan pemain di Tim B.");
        }
    }

    /**
     * Custom Binary Search method untuk mencari dan MENGHITUNG jumlah duplikat (karena array bisa jadi memiliki nilai yang sama).
     */
    public static int hitungDenganBinarySearch(List<Pemain> list, int target, String tipe) {
        int left = 0;
        int right = list.size() - 1;
        int count = 0;
        int foundIndex = -1;

        // Proses Binary Search standar
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midVal = tipe.equals("tinggi") ? list.get(mid).tinggi : list.get(mid).berat;

            if (midVal == target) {
                foundIndex = mid; // Ketemu salah satunya
                break;
            } else if (midVal < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        // Jika ketemu, cek ke kiri dan ke kanan untuk menghitung jumlah (karena data mungkin ada yang dobel)
        if (foundIndex != -1) {
            count = 1;
            // Cek kiri
            int i = foundIndex - 1;
            while (i >= 0 && (tipe.equals("tinggi") ? list.get(i).tinggi : list.get(i).berat) == target) {
                count++;
                i--;
            }
            // Cek kanan
            int j = foundIndex + 1;
            while (j < list.size() && (tipe.equals("tinggi") ? list.get(j).tinggi : list.get(j).berat) == target) {
                count++;
                j++;
            }
        }
        return count;
    }
}