class Lagu {
    String judul;
    String artis;
    double durasi;

    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }
}

public class PlaylistRekursif {
    // Menghitung total durasi lagu secara rekursif
    public static double totalDurasi(Lagu[] list, int n) {
        if (n == 0) return 0;
        return list[n - 1].durasi + totalDurasi(list, n - 1);
    }

    // Menampilkan lagu dari belakang ke depan
    public static void tampilkanMundur(Lagu[] list, int index) {
        if (index < 0) return;

        System.out.println((index + 1) + ". " + list[index].judul);
        tampilkanMundur(list, index - 1);
    }

    // Mencari durasi lagu terpanjang
    public static double cariDurasiTerpanjang(Lagu[] list, int index) {
        if (index == 0) return list[0].durasi;

        double maxSebelumnya = cariDurasiTerpanjang(list, index - 1);
        return Math.max(list[index].durasi, maxSebelumnya);
    }

    // Method untuk menguji waktu eksekusi
    public static void ujiWaktu(Lagu[] playlist) {
        int n = playlist.length;

        long start1 = System.nanoTime();
        totalDurasi(playlist, n);
        long end1 = System.nanoTime();

        long start2 = System.nanoTime();
        tampilkanMundur(playlist, n - 1);
        long end2 = System.nanoTime();

        long start3 = System.nanoTime();
        cariDurasiTerpanjang(playlist, n - 1);
        long end3 = System.nanoTime();

        double t1 = (end1 - start1) / 1_000_000.0;
        double t2 = (end2 - start2) / 1_000_000.0;
        double t3 = (end3 - start3) / 1_000_000.0;

        System.out.printf("n = %d | totalDurasi: %.2f ms | tampilkanMundur: %.2f ms | cariDurasiTerpanjang: %.2f ms\n\n", n, t1, t2, t3);
    }

    public static void main(String[] args) {

        Lagu[] playlist = {
            new Lagu("Perfect", "Ed Sheeran", 4.23),
            new Lagu("Shivers", "Ed Sheeran", 3.50),
            new Lagu("Fix You", "Coldplay", 4.52),
            new Lagu("Yellow", "Coldplay", 4.20),
            new Lagu("Viva La Vida", "Coldplay", 4.52)
        };

        int n = playlist.length;

        Lagu[] playlist3 = {
            new Lagu("Perfect", "Ed Sheeran", 4.23),
            new Lagu("Shivers", "Ed Sheeran", 3.50),
            new Lagu("Fix You", "Coldplay", 4.52)
        };

        Lagu[] playlist10 = {
            new Lagu("Perfect", "Ed Sheeran", 4.23),
            new Lagu("Shivers", "Ed Sheeran", 3.50),
            new Lagu("Fix You", "Coldplay", 4.52),
            new Lagu("Yellow", "Coldplay", 4.20),
            new Lagu("Viva La Vida", "Coldplay", 4.52),
            new Lagu("Paradise", "Coldplay", 4.38),
            new Lagu("Photograph", "Ed Sheeran", 4.18),
            new Lagu("Happier", "Ed Sheeran", 3.27),
            new Lagu("A Sky Full of Stars", "Coldplay", 4.28),
            new Lagu("Thinking Out Loud", "Ed Sheeran", 4.41)
        };

        System.out.println("=== ANALISIS REKURSIF PLAYLIST ===");
        System.out.println("Jumlah lagu : " + n);

        long start1 = System.nanoTime();

        for (int i = 0; i < 10000; i++) {
            totalDurasi(playlist, n);
        }

        long end1 = System.nanoTime();
        double total = totalDurasi(playlist, n);

        long start2 = System.nanoTime();

        for (int i = 0; i < 10000; i++) {
            cariDurasiTerpanjang(playlist, n - 1);
        }

        long end2 = System.nanoTime();
        double maxDurasi = cariDurasiTerpanjang(playlist, n - 1);

        System.out.println("\nDaftar lagu (ditampilkan terbalik):");

        long start3 = System.nanoTime();

        tampilkanMundur(playlist, n - 1); 

        long end3 = System.nanoTime();

        System.out.printf("\nTotal durasi : %.2f menit\n", total);

        System.out.print("Lagu terpanjang : ");
        for (Lagu lagu : playlist) {
            if (lagu.durasi == maxDurasi) {
                System.out.println(lagu.judul + " - " + lagu.artis + " (" + lagu.durasi + " menit)");
                break;
            }
        }

        double waktu1 = (end1 - start1) / 1_000_000.0;
        double waktu2 = (end2 - start2) / 1_000_000.0;
        double waktu3 = (end3 - start3) / 1_000_000.0;

        System.out.println("\nExecution Time:");
        System.out.println("totalDurasi: " + waktu1 + " ms");
        System.out.println("cariDurasiTerpanjang: " + waktu2 + " ms");
        System.out.println("tampilkanMundur: " + waktu3 + " ms");

        System.out.println("\n=== EKSPERIMEN WAKTU EKSEKUSI ===");

        ujiWaktu(playlist3); // n = 3
        ujiWaktu(playlist);  // n = 5 (playlist utama kamu)
        ujiWaktu(playlist10); // n = 10
    }
}