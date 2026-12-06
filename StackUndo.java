import java.util.*;

public class StackUndo {
    
    // Struktur data untuk menyimpan riwayat perubahan skor (untuk fitur Undo)
    public static class UndoData {
        int index;          // Menyimpan posisi/indeks pertandingan yang diubah
        String skorLama;    // Menyimpan skor sebelum diubah

        public UndoData(int index, String skorLama) {
            this.index = index;
            this.skorLama = skorLama;
        }
    }

    // Menggunakan Stack bawaan Java untuk menampung riwayat undo
    public static Stack<UndoData> riwayatUndo = new Stack<>();

    // Fungsi untuk mengubah skor pertandingan sekaligus mencatat riwayat ke Stack
    public static void ubahSkor(Scanner input, ArrayList<Main.Pertandingan> jadwal) {
        System.out.println("\n┌────────────────────────────────────────────────┐");
        System.out.println("│           [✎] UBAH SKOR PERTANDINGAN           │");
        System.out.println("├────┬───────────────────────────┬───────────────┤");
        System.out.println("│ No │ Pertandingan              │ Skor Saat Ini │");
        System.out.println("├────┼───────────────────────────┼───────────────┤");

        // Cek apakah daftar jadwal pertandingan kosong atau belum ada
        if (jadwal.isEmpty()) {
            System.out.println("│ -  │ (Belum ada jadwal pertandingan)           │");
            System.out.println("└────┴───────────────────────────┴───────────────┘");
            return;
        }

        // Tampilkan daftar pertandingan yang bisa diubah skornya
        for (int i = 0; i < jadwal.size(); i++) {
            Main.Pertandingan p = jadwal.get(i);
            System.out.printf("│ %-2d │ %-25s │ %-13s │%n",
                    (i + 1), p.nama, p.skor);
        }
        System.out.println("└────┴───────────────────────────┴───────────────┘");

        System.out.print("  ➤ Pilih nomor pertandingan : ");
        int nomor = input.nextInt() - 1;
        input.nextLine(); // Membersihkan sisa *enter* pada scanner

        // Validasi nomor pilihan pertandingan
        if (nomor < 0 || nomor >= jadwal.size()) {
            System.out.println("  [!] Nomor pertandingan tidak valid!");
            return;
        }

        System.out.print("  ➤ Masukkan skor baru       : ");
        String skorBaru = input.nextLine();

        // SIMPAN KE STACK: Masukkan data skor lama ke riwayat sebelum skornya ditimpa
        Main.Pertandingan target = jadwal.get(nomor);
        riwayatUndo.push(new UndoData(nomor, target.skor));
        
        // Perbarui skor pertandingan dengan yang baru
        target.skor = skorBaru;

        System.out.println("  [✓] Skor berhasil diperbarui! (Riwayat Undo tersimpan)");
    }

    // Fungsi untuk membatalkan (Undo) perubahan skor terakhir menggunakan Stack (LIFO)
    public static void undoSkor(ArrayList<Main.Pertandingan> jadwal) {
        System.out.println("\n┌──────────────────────────────────────────┐");
        System.out.println("│         [↺] UNDO PERUBAHAN SKOR          │");
        System.out.println("└──────────────────────────────────────────┘");

        // Cek apakah tumpukan stack kosong (tidak ada riwayat)
        if (riwayatUndo.isEmpty()) {
            System.out.println("  [!] Tidak ada riwayat perubahan untuk di-Undo.");
            return;
        }

        // Ambil data perubahan terakhir dari Stack (Prinsip LIFO: Last In, First Out)
        UndoData data = riwayatUndo.pop();
        Main.Pertandingan target = jadwal.get(data.index);
        String skorSebelumUndo = target.skor;
        
        // Kembalikan skor pertandingan ke nilai lamanya
        target.skor = data.skorLama;

        System.out.println("  [✓] Undo berhasil untuk: " + target.nama);
        System.out.println("  [i] Skor dikembalikan dari [" + skorSebelumUndo + "] ke [" + data.skorLama + "]");
    }
}