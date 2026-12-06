import java.util.*;

public class QueueManager {
    
    // Menggunakan Queue bawaan Java (LinkedList) untuk menampung antrean tim
    public static Queue<String> antrean = new LinkedList<>();

    // Fungsi untuk menambahkan tim baru ke dalam antrean (Enqueue)
    public static void tambahAntrean(Scanner input) {
        System.out.println("\n┌──────────────────────────────────────────┐");
        System.out.println("│          [+] TAMBAH ANTREAN TIM          │");
        System.out.println("└──────────────────────────────────────────┘");
        System.out.print("  ➤ Masukkan nama tim : ");
        String nama = input.nextLine().trim();

        // Validasi jika nama tim kosong
        if (nama.isEmpty()) {
            System.out.println("  [!] Nama tim tidak boleh kosong!");
            return;
        }

        // Masukkan tim ke belakang antrean menggunakan method offer()
        antrean.offer(nama);
        System.out.println("  [✓] Berhasil! '" + nama + "' masuk ke urutan ke-" + antrean.size() + ".");
    }

    // Fungsi untuk memproses atau melayani tim yang ada di urutan terdepan (Dequeue)
    public static void prosesAntrean() {
        System.out.println("\n┌──────────────────────────────────────────┐");
        System.out.println("│          [»] PROSES ANTREAN TIM          │");
        System.out.println("└──────────────────────────────────────────┘");
        
        // Cek apakah antrean kosong
        if (antrean.isEmpty()) {
            System.out.println("  [!] Antrean saat ini kosong.");
        } else {
            // Ambil dan hapus tim terdepan dari antrean menggunakan method poll()
            String diproses = antrean.poll();
            System.out.println("  [★] Sedang memproses : " + diproses);
            System.out.println("  [i] Sisa antrean     : " + antrean.size() + " tim");
        }
    }

    // Fungsi untuk menampilkan daftar seluruh tim yang sedang mengantre dalam bentuk tabel estetik
    public static void tampilkanAntrean() {
        System.out.println("\n┌──────────────────────────────────────────┐");
        System.out.println("│          [≡] DAFTAR ANTREAN TIM          │");
        System.out.println("├────┬─────────────────────────────────────┤");
        System.out.println("│ No │ Nama Tim                            │");
        System.out.println("├────┼─────────────────────────────────────┤");

        // Cek apakah antrean kosong
        if (antrean.isEmpty()) {
            System.out.println("│ -  │ (Belum ada tim di dalam antrean)    │");
        } else {
            int no = 1;
            // Perulangan untuk menampilkan setiap tim di dalam Queue
            for (String tim : antrean) {
                System.out.printf("│ %-2d │ %-35s │%n", no++, tim);
            }
        }
        System.out.println("└────┴─────────────────────────────────────┘");
    }
}