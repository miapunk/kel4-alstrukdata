import java.util.*;

public class QueueManager {
    public static Queue<String> antrean = new LinkedList<>();

    public static void tambahAntrean(Scanner input) {
        System.out.println("\n┌──────────────────────────────────────────┐");
        System.out.println("│          [+] TAMBAH ANTREAN TIM          │");
        System.out.println("└──────────────────────────────────────────┘");
        System.out.print("  ➤ Masukkan nama tim : ");
        String nama = input.nextLine().trim();

        if (nama.isEmpty()) {
            System.out.println("  [!] Nama tim tidak boleh kosong!");
            return;
        }

        antrean.offer(nama);
        System.out.println("  [✓] Berhasil! '" + nama + "' masuk ke urutan ke-" + antrean.size() + ".");
    }

    public static void prosesAntrean() {
        System.out.println("\n┌──────────────────────────────────────────┐");
        System.out.println("│          [»] PROSES ANTREAN TIM          │");
        System.out.println("└──────────────────────────────────────────┘");
        if (antrean.isEmpty()) {
            System.out.println("  [!] Antrean saat ini kosong.");
        } else {
            String diproses = antrean.poll();
            System.out.println("  [★] Sedang memproses : " + diproses);
            System.out.println("  [i] Sisa antrean     : " + antrean.size() + " tim");
        }
    }

    public static void tampilkanAntrean() {
        System.out.println("\n┌──────────────────────────────────────────┐");
        System.out.println("│          [≡] DAFTAR ANTREAN TIM          │");
        System.out.println("├────┬─────────────────────────────────────┤");
        System.out.println("│ No │ Nama Tim                            │");
        System.out.println("├────┼─────────────────────────────────────┤");

        if (antrean.isEmpty()) {
            System.out.println("│ -  │ (Belum ada tim di dalam antrean)    │");
        } else {
            int no = 1;
            for (String tim : antrean) {
                System.out.printf("│ %-2d │ %-35s │%n", no++, tim);
            }
        }
        System.out.println("└────┴─────────────────────────────────────┘");
    }
}
