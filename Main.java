import java.util.*;
import java.io.*;
import java.nio.file.*;

// =====================================================
// SISTEM MANAJEMEN TURNAMEN
// PERTEMUAN 15 - ANGGOTA 1 SAMPAI 5
// =====================================================

public class Main {

    static Scanner input = new Scanner(System.in);

    // =================================================
    // ANGGOTA 1 - DATA UTAMA
    // =================================================

    static class Tim {
        String id;
        String nama;
        String[] pemain;
        int poin;

        Tim(String id, String nama, String[] pemain) {
            this.id = id;
            this.nama = nama;
            this.pemain = pemain;
            this.poin = 0;
        }
    }

    static class Pertandingan {
        String nama;
        String skor;

        Pertandingan(String nama, String skor) {
            this.nama = nama;
            this.skor = skor;
        }
    }

    static ArrayList<Tim> daftarTim = new ArrayList<>();
    static ArrayList<Pertandingan> jadwal = new ArrayList<>();

    static void isiDataAwal() {
        daftarTim.add(new Tim("T01", "Garuda FC",
                new String[]{"Andi", "Budi"}));

        daftarTim.add(new Tim("T02", "Elang FC",
                new String[]{"Candra", "Doni"}));

        daftarTim.add(new Tim("T03", "Harimau FC",
                new String[]{"Eko", "Fajar"}));

        daftarTim.add(new Tim("T04", "Rajawali FC",
                new String[]{"Gilang", "Hadi"}));

        jadwal.add(new Pertandingan(
                "Garuda FC vs Elang FC", "2-1"));

        jadwal.add(new Pertandingan(
                "Harimau FC vs Rajawali FC", "1-1"));
    }

    static void tampilkanData() {
        System.out.println("\n===== DATA TIM TURNAMEN =====");

        for (Tim t : daftarTim) {
            System.out.println("\nID Tim   : " + t.id);
            System.out.println("Nama     : " + t.nama);
            System.out.println("Pemain   : " +
                    String.join(", ", t.pemain));
            System.out.println("Poin     : " + t.poin);
        }

        System.out.println("\n===== JADWAL DAN SKOR =====");

        for (int i = 0; i < jadwal.size(); i++) {
            Pertandingan p = jadwal.get(i);

            System.out.println((i + 1) + ". " +
                    p.nama + " | Skor: " + p.skor);
        }
    }

    // MESIN KARAKTER DAN MESIN KATA

    static void bacaTeks() {
        System.out.print("Masukkan teks: ");
        String teks = input.nextLine();

        System.out.println("\nPembacaan Karakter:");

        for (int i = 0; i < teks.length(); i++) {
            System.out.println(teks.charAt(i));
        }

        System.out.println("\nPembacaan Kata:");

        String[] kata = teks.trim().split("\\s+");

        if (!teks.trim().isEmpty()) {
            for (String k : kata) {
                System.out.println(k);
            }
        }
    }

    static void bacaFile() {
        System.out.print("Masukkan nama file: ");
        String namaFile = input.nextLine();

        try {
            String isi = Files.readString(
                    Paths.get(namaFile));

            System.out.println("\nIsi File:");
            System.out.println(isi);

            System.out.println("\nHasil Pembacaan Kata:");

            for (String kata : isi.split("\\s+")) {
                if (!kata.isEmpty()) {
                    System.out.println(kata);
                }
            }

        } catch (IOException e) {
            System.out.println(
                    "File tidak ditemukan atau tidak dapat dibaca.");
        }
    }

    // =================================================
    // ANGGOTA 2 - ARRAY, LIST, DAN MATRIKS
    // =================================================

    static String[] listStatis = {
        "T01", "T02", "T03", "T04"
    };

    static ArrayList<String> listDinamis =
            new ArrayList<>();

    static String[] venue = {
        "Stadion A",
        "Stadion B",
        "GOR C",
        "Lapangan D"
    };

    static int[][] matriksJarak = {
        {0, 5, 8, 10},
        {5, 0, 4, 7},
        {8, 4, 0, 3},
        {10, 7, 3, 0}
    };

    static void tampilkanListStatis() {
        System.out.println("\n===== ARRAY / LIST STATIS =====");

        for (String data : listStatis) {
            System.out.println(data);
        }
    }

    static void tambahListDinamis() {
        System.out.print("Masukkan nama tim: ");
        String nama = input.nextLine();

        listDinamis.add(nama);

        System.out.println("Data berhasil ditambahkan.");
    }

    static void tampilkanListDinamis() {
        System.out.println("\n===== LIST DINAMIS =====");

        if (listDinamis.isEmpty()) {
            System.out.println("List masih kosong.");
            return;
        }

        for (String data : listDinamis) {
            System.out.println(data);
        }
    }

    static void tampilkanMatriks() {
        System.out.println("\n===== MATRIKS JARAK VENUE =====");

        System.out.printf("%-15s", "");

        for (String v : venue) {
            System.out.printf("%-15s", v);
        }

        System.out.println();

        for (int i = 0; i < matriksJarak.length; i++) {
            System.out.printf("%-15s", venue[i]);

            for (int j = 0; j < matriksJarak[i].length; j++) {
                System.out.printf("%-15d", matriksJarak[i][j]);
            }

            System.out.println();
        }
    }

    static void menuPenyimpanan() {
        while (true) {
            System.out.println("\n===== MENU PENYIMPANAN DATA =====");
            System.out.println("1. Tampilkan Array/List Statis");
            System.out.println("2. Tambah List Dinamis");
            System.out.println("3. Tampilkan List Dinamis");
            System.out.println("4. Tampilkan Matriks");
            System.out.println("5. Kembali");

            int pilih = bacaAngka("Pilih menu: ");

            switch (pilih) {
                case 1:
                    tampilkanListStatis();
                    break;

                case 2:
                    tambahListDinamis();
                    break;

                case 3:
                    tampilkanListDinamis();
                    break;

                case 4:
                    tampilkanMatriks();
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    // =================================================
    // ANGGOTA 3 - QUEUE, STACK, DAN HASH TABLE (UI PRO)
    // =================================================

    static Queue<String> antrean = new LinkedList<>();

    static class UndoData {
        int index;
        String skorLama;

        UndoData(int index, String skorLama) {
            this.index = index;
            this.skorLama = skorLama;
        }
    }

    static Stack<UndoData> riwayatUndo = new Stack<>();

    static HashMap<String, Tim> hashTim = new HashMap<>();

    static void buatHashTable() {
        hashTim.clear();
        for (Tim t : daftarTim) {
            hashTim.put(t.id, t);
        }
    }

    // QUEUE

    static void tambahAntrean() {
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

    static void prosesAntrean() {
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

    static void tampilkanAntrean() {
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

    // STACK / UNDO

    static void ubahSkor() {
        System.out.println("\n┌────────────────────────────────────────────────┐");
        System.out.println("│           [✎] UBAH SKOR PERTANDINGAN           │");
        System.out.println("├────┬───────────────────────────┬───────────────┤");
        System.out.println("│ No │ Pertandingan              │ Skor Saat Ini │");
        System.out.println("├────┼───────────────────────────┼───────────────┤");

        if (jadwal.isEmpty()) {
            System.out.println("│ -  │ (Belum ada jadwal pertandingan)           │");
            System.out.println("└────┴───────────────────────────┴───────────────┘");
            return;
        }

        for (int i = 0; i < jadwal.size(); i++) {
            System.out.printf("│ %-2d │ %-25s │ %-13s │%n",
                    (i + 1), jadwal.get(i).nama, jadwal.get(i).skor);
        }
        System.out.println("└────┴───────────────────────────┴───────────────┘");

        int nomor = bacaAngka("  ➤ Pilih nomor pertandingan : ") - 1;

        if (nomor < 0 || nomor >= jadwal.size()) {
            System.out.println("  [!] Nomor pertandingan tidak valid!");
            return;
        }

        System.out.print("  ➤ Masukkan skor baru       : ");
        String skorBaru = input.nextLine();

        riwayatUndo.push(new UndoData(nomor, jadwal.get(nomor).skor));
        jadwal.get(nomor).skor = skorBaru;

        System.out.println("  [✓] Skor berhasil diperbarui! (Riwayat Undo tersimpan)");
    }

    static void undoSkor() {
        System.out.println("\n┌──────────────────────────────────────────┐");
        System.out.println("│         [↺] UNDO PERUBAHAN SKOR          │");
        System.out.println("└──────────────────────────────────────────┘");

        if (riwayatUndo.isEmpty()) {
            System.out.println("  [!] Tidak ada riwayat perubahan untuk di-Undo.");
            return;
        }

        UndoData data = riwayatUndo.pop();
        String skorSebelumUndo = jadwal.get(data.index).skor;
        jadwal.get(data.index).skor = data.skorLama;

        System.out.println("  [✓] Undo berhasil untuk: " + jadwal.get(data.index).nama);
        System.out.println("  [i] Skor dikembalikan dari [" + skorSebelumUndo + "] ke [" + data.skorLama + "]");
    }

    // HASH TABLE

    static void cariID() {
        buatHashTable(); // Memastikan data Hash Table selalu sinkron dengan daftarTim terbaru
        System.out.println("\n┌──────────────────────────────────────────┐");
        System.out.println("│         [?] PENCARIAN TIM BY ID          │");
        System.out.println("└──────────────────────────────────────────┘");
        System.out.print("  ➤ Masukkan ID tim : ");
        String id = input.nextLine().trim().toUpperCase();

        Tim t = hashTim.get(id);

        if (t != null) {
            System.out.println("  ┌──────────────────────────────────────┐");
            System.out.println("  │ [✓] DATA TIM DITEMUKAN               │");
            System.out.println("  ├──────────────────────────────────────┤");
            System.out.printf("  │ ID Tim   : %-25s │%n", t.id);
            System.out.printf("  │ Nama Tim : %-25s │%n", t.nama);
            System.out.printf("  │ Poin     : %-25d │%n", t.poin);
            System.out.println("  └──────────────────────────────────────┘");
        } else {
            System.out.println("  [✗] Tim dengan ID '" + id + "' tidak ditemukan!");
        }
    }

    static void menuAntreanUndo() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════════╗");
            System.out.println("║     MENU ANTREAN, UNDO & PENCARIAN ID    ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║  [1] Tambah Antrean Tim                  ║");
            System.out.println("║  [2] Proses Antrean Berikutnya           ║");
            System.out.println("║  [3] Tampilkan Daftar Antrean            ║");
            System.out.println("║  [4] Ubah Skor Pertandingan              ║");
            System.out.println("║  [5] Undo Perubahan Skor                 ║");
            System.out.println("║  [6] Cari Tim dengan ID (Hash Table)     ║");
            System.out.println("║  [7] Kembali ke Menu Utama               ║");
            System.out.println("╚══════════════════════════════════════════╝");
            System.out.printf("  Status: %d Antrean | %d Riwayat Undo%n", antrean.size(), riwayatUndo.size());

            int pilih = bacaAngka("  ➤ Pilih menu (1-7) : ");

            switch (pilih) {
                case 1:
                    tambahAntrean();
                    break;
                case 2:
                    prosesAntrean();
                    break;
                case 3:
                    tampilkanAntrean();
                    break;
                case 4:
                    ubahSkor();
                    break;
                case 5:
                    undoSkor();
                    break;
                case 6:
                    cariID();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("  [!] Pilihan tidak valid! Masukkan angka 1-7.");
            }
        }
    }
    // =================================================
    // ANGGOTA 4 - SORTING
    // =================================================

    static int[] dataAngka = {35, 20, 50, 10, 40};

    static int[] selectionSort(int[] data) {
        int[] hasil = data.clone();

        for (int i = 0; i < hasil.length; i++) {
            int min = i;

            for (int j = i + 1; j < hasil.length; j++) {
                if (hasil[j] < hasil[min]) {
                    min = j;
                }
            }

            int temp = hasil[i];
            hasil[i] = hasil[min];
            hasil[min] = temp;
        }

        return hasil;
    }

    static int[] insertionSort(int[] data) {
        int[] hasil = data.clone();

        for (int i = 1; i < hasil.length; i++) {
            int nilai = hasil[i];
            int j = i - 1;

            while (j >= 0 && hasil[j] > nilai) {
                hasil[j + 1] = hasil[j];
                j--;
            }

            hasil[j + 1] = nilai;
        }

        return hasil;
    }

    static int[] shellSort(int[] data) {
        int[] hasil = data.clone();

        for (int gap = hasil.length / 2;
             gap > 0; gap /= 2) {

            for (int i = gap; i < hasil.length; i++) {
                int nilai = hasil[i];
                int j = i;

                while (j >= gap &&
                       hasil[j - gap] > nilai) {
                    hasil[j] = hasil[j - gap];
                    j -= gap;
                }

                hasil[j] = nilai;
            }
        }

        return hasil;
    }

    static int[] quickSort(int[] data) {
        int[] hasil = data.clone();
        quickSortProses(hasil, 0, hasil.length - 1);
        return hasil;
    }

    static void quickSortProses(int[] data, int low, int high) {
        if (low < high) {
            int pivot = data[high];
            int i = low - 1;

            for (int j = low; j < high; j++) {
                if (data[j] <= pivot) {
                    i++;

                    int temp = data[i];
                    data[i] = data[j];
                    data[j] = temp;
                }
            }

            int temp = data[i + 1];
            data[i + 1] = data[high];
            data[high] = temp;

            int posisi = i + 1;

            quickSortProses(data, low, posisi - 1);
            quickSortProses(data, posisi + 1, high);
        }
    }

    // =================================================
    // ANGGOTA 4 - SEARCHING
    // =================================================

    static int linearSearch(int[] data, int target) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                return i;
            }
        }

        return -1;
    }

    static int binarySearch(int[] data, int target) {
        int kiri = 0;
        int kanan = data.length - 1;

        while (kiri <= kanan) {
            int tengah = (kiri + kanan) / 2;

            if (data[tengah] == target) {
                return tengah;
            } else if (data[tengah] < target) {
                kiri = tengah + 1;
            } else {
                kanan = tengah - 1;
            }
        }

        return -1;
    }

    // =================================================
    // ANGGOTA 4 - REKURSI
    // =================================================

    static int jumlahPertandingan(int jumlahTim) {
        if (jumlahTim <= 1) {
            return 0;
        }

        return jumlahTim - 1;
    }

    static int jumlahBabak(int jumlahTim) {
        if (jumlahTim <= 1) {
            return 0;
        }

        int kapasitas = 1;
        int babak = 0;

        while (kapasitas < jumlahTim) {
            kapasitas *= 2;
            babak++;
        }

        return babak;
    }

    static void menuPengolahan() {
        while (true) {
            System.out.println("\n===== MENU SORTING, SEARCHING, REKURSI =====");
            System.out.println("Data awal: " + Arrays.toString(dataAngka));
            System.out.println("1. Selection Sort");
            System.out.println("2. Insertion Sort");
            System.out.println("3. Shell Sort");
            System.out.println("4. Quick Sort");
            System.out.println("5. Linear Search");
            System.out.println("6. Binary Search");
            System.out.println("7. Hitung Jumlah Pertandingan");
            System.out.println("8. Hitung Jumlah Babak");
            System.out.println("9. Kembali");

            int pilih = bacaAngka("Pilih menu: ");

            switch (pilih) {
                case 1:
                    System.out.println("Hasil Selection Sort: " +
                            Arrays.toString(selectionSort(dataAngka)));
                    break;

                case 2:
                    System.out.println("Hasil Insertion Sort: " +
                            Arrays.toString(insertionSort(dataAngka)));
                    break;

                case 3:
                    System.out.println("Hasil Shell Sort: " +
                            Arrays.toString(shellSort(dataAngka)));
                    break;

                case 4:
                    System.out.println("Hasil Quick Sort: " +
                            Arrays.toString(quickSort(dataAngka)));
                    break;

                case 5:
                    int cariLinear = bacaAngka("Angka yang dicari: ");
                    int hasilLinear = linearSearch(dataAngka, cariLinear);

                    if (hasilLinear != -1) {
                        System.out.println("Ditemukan pada indeks: " +
                                hasilLinear);
                    } else {
                        System.out.println("Data tidak ditemukan.");
                    }
                    break;

                case 6:
                    int cariBinary = bacaAngka("Angka yang dicari: ");
                    int hasilBinary = binarySearch(
                            quickSort(dataAngka), cariBinary);

                    if (hasilBinary != -1) {
                        System.out.println("Ditemukan pada indeks " +
                                hasilBinary + " dari data terurut.");
                    } else {
                        System.out.println("Data tidak ditemukan.");
                    }
                    break;

                case 7:
                    System.out.println("Jumlah pertandingan: " +
                            jumlahPertandingan(daftarTim.size()));
                    break;

                case 8:
                    System.out.println("Jumlah babak: " +
                            jumlahBabak(daftarTim.size()));
                    break;

                case 9:
                    return;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    // =================================================
    // ANGGOTA 5 - TREE / BINARY TREE
    // =================================================

    static class Node {
        String nama;
        Node kiri;
        Node kanan;

        Node(String nama) {
            this.nama = nama;
        }
    }

    static Node buatTree() {
        Node root = new Node("FINAL");

        root.kiri = new Node("SEMIFINAL 1");
        root.kanan = new Node("SEMIFINAL 2");

        root.kiri.kiri = new Node(daftarTim.get(0).nama);
        root.kiri.kanan = new Node(daftarTim.get(1).nama);

        root.kanan.kiri = new Node(daftarTim.get(2).nama);
        root.kanan.kanan = new Node(daftarTim.get(3).nama);

        return root;
    }

    static void tampilkanTree(Node node, int level, String posisi) {
        if (node == null) {
            return;
        }

        for (int i = 0; i < level; i++) {
            System.out.print("   ");
        }

        System.out.println(posisi + ": " + node.nama);

        tampilkanTree(node.kiri, level + 1, "KIRI");
        tampilkanTree(node.kanan, level + 1, "KANAN");
    }

    static void menuTree() {
        System.out.println("\n===== BAGAN TURNAMEN BINARY TREE =====");

        Node root = buatTree();

        tampilkanTree(root, 0, "ROOT");

        System.out.println("\nJumlah tim: " + daftarTim.size());
        System.out.println("Jumlah pertandingan: " +
                jumlahPertandingan(daftarTim.size()));
    }

    // =================================================
    // ANGGOTA 5 - GRAPH BERBOBOT
    // =================================================

    static Map<String, Map<String, Integer>> graf =
            new LinkedHashMap<>();

    static void tambahHubungan(String a, String b, int jarak) {
        graf.get(a).put(b, jarak);
        graf.get(b).put(a, jarak);
    }

    static void buatGraf() {
        for (String v : venue) {
            graf.put(v, new LinkedHashMap<>());
        }

        tambahHubungan("Stadion A", "Stadion B", 5);
        tambahHubungan("Stadion A", "GOR C", 8);
        tambahHubungan("Stadion B", "GOR C", 4);
        tambahHubungan("Stadion B", "Lapangan D", 7);
        tambahHubungan("GOR C", "Lapangan D", 3);
    }

    static void tampilkanGrafBerbobot() {
        System.out.println("\n===== GRAF BERBOBOT =====");

        for (String asal : graf.keySet()) {
            for (String tujuan : graf.get(asal).keySet()) {
                if (asal.compareTo(tujuan) < 0) {
                    System.out.println(
                            asal + " <--> " + tujuan +
                            " | Jarak: " +
                            graf.get(asal).get(tujuan) + " km");
                }
            }
        }
    }

    // GRAF TAK BERBOBOT

    static void tampilkanGrafTakBerbobot() {
        System.out.println("\n===== GRAF TAK BERBOBOT =====");

        for (String asal : graf.keySet()) {
            System.out.print(asal + " terhubung dengan: ");

            System.out.println(
                    String.join(", ", graf.get(asal).keySet()));
        }
    }

    // DIJKSTRA - RUTE TERPENDEK

    static void cariRuteTerpendek() {
        System.out.println("\nDaftar Venue:");

        for (String v : graf.keySet()) {
            System.out.println("- " + v);
        }

        System.out.print("\nVenue awal: ");
        String awal = input.nextLine();

        System.out.print("Venue tujuan: ");
        String tujuan = input.nextLine();

        if (!graf.containsKey(awal) ||
            !graf.containsKey(tujuan)) {
            System.out.println("Venue tidak ditemukan!");
            return;
        }

        Map<String, Integer> jarak = new HashMap<>();
        Map<String, String> sebelumnya = new HashMap<>();

        for (String v : graf.keySet()) {
            jarak.put(v, Integer.MAX_VALUE);
        }

        jarak.put(awal, 0);

        PriorityQueue<String> antrean =
                new PriorityQueue<>(
                        Comparator.comparingInt(jarak::get));

        antrean.add(awal);

        while (!antrean.isEmpty()) {
            String sekarang = antrean.poll();

            if (sekarang.equals(tujuan)) {
                break;
            }

            for (String tetangga : graf.get(sekarang).keySet()) {
                int bobot = graf.get(sekarang).get(tetangga);

                int jarakBaru = jarak.get(sekarang) + bobot;

                if (jarakBaru < jarak.get(tetangga)) {
                    jarak.put(tetangga, jarakBaru);
                    sebelumnya.put(tetangga, sekarang);

                    // Menambahkan kandidat baru ke antrean
                    antrean.remove(tetangga);
                    antrean.add(tetangga);
                }
            }
        }

        if (jarak.get(tujuan) == Integer.MAX_VALUE) {
            System.out.println("Rute tidak ditemukan!");
            return;
        }

        List<String> rute = new ArrayList<>();
        String sekarang = tujuan;

        while (sekarang != null) {
            rute.add(sekarang);

            if (sekarang.equals(awal)) {
                break;
            }

            sekarang = sebelumnya.get(sekarang);
        }

        Collections.reverse(rute);

        System.out.println("\nRute terpendek: " +
                String.join(" -> ", rute));

        System.out.println("Total jarak: " +
                jarak.get(tujuan) + " km");
    }

    static void menuGraf() {
        while (true) {
            System.out.println("\n===== MENU GRAF VENUE =====");
            System.out.println("1. Tampilkan Graf Berbobot");
            System.out.println("2. Tampilkan Graf Tak Berbobot");
            System.out.println("3. Cari Rute Terpendek");
            System.out.println("4. Kembali");

            int pilih = bacaAngka("Pilih menu: ");

            switch (pilih) {
                case 1:
                    tampilkanGrafBerbobot();
                    break;

                case 2:
                    tampilkanGrafTakBerbobot();
                    break;

                case 3:
                    cariRuteTerpendek();
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    // =================================================
    // FUNGSI INPUT ANGKA
    // =================================================

    static int bacaAngka(String pesan) {
        while (true) {
            System.out.print(pesan);

            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang benar!");
            }
        }
    }

    // =================================================
    // ANGGOTA 5 - MENU UTAMA
    // =================================================

    static void menuUtama() {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("       SISTEM MANAJEMEN TURNAMEN");
            System.out.println("========================================");
            System.out.println("1. Data Tim, Pemain, Jadwal, dan Skor");
            System.out.println("2. Pembacaan Teks dan File");
            System.out.println("3. Penyimpanan Data (Array, List, Matriks)");
            System.out.println("4. Antrean, Undo, dan Hash Table");
            System.out.println("5. Sorting, Searching, dan Rekursi");
            System.out.println("6. Bagan Pertandingan (Tree)");
            System.out.println("7. Peta Venue (Graf)");
            System.out.println("8. Keluar");
            System.out.println("========================================");

            int pilih = bacaAngka("Pilih menu (1-8): ");

            switch (pilih) {
                case 1:
                    tampilkanData();
                    break;

                case 2:
                    System.out.println("\n1. Baca Teks");
                    System.out.println("2. Baca File");

                    int sub = bacaAngka("Pilih: ");

                    if (sub == 1) {
                        bacaTeks();
                    } else if (sub == 2) {
                        bacaFile();
                    } else {
                        System.out.println("Pilihan tidak valid!");
                    }
                    break;

                case 3:
                    menuPenyimpanan();
                    break;

                case 4:
                    menuAntreanUndo();
                    break;

                case 5:
                    menuPengolahan();
                    break;

                case 6:
                    menuTree();
                    break;

                case 7:
                    menuGraf();
                    break;

                case 8:
                    System.out.println(
                            "\nProgram selesai. Terima kasih!");
                    return;

                default:
                    System.out.println(
                            "Pilihan tidak valid!");
            }
        }
    }

    // =================================================
    // MAIN PROGRAM
    // =================================================

    public static void main(String[] args) {
        isiDataAwal();
        buatHashTable();
        buatGraf();

        menuUtama();
    }
}