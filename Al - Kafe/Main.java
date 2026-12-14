import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Kafe kafe = new Kafe("AL - KAFE", "Jl. Menur Pumpungan, Surabaya");
    private static List<Pesanan> riwayatPesanan = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int nomorOrder = 1;

    public static void main(String[] args) {
        inisialisasiMenu();

        boolean jalan = true;
        while (jalan) {
            System.out.println("\n=== SISTEM KASIR " + kafe.getNamaKafe() + " ===");
            System.out.println("1. [Alur 1] Lihat Daftar Menu & Stok");
            System.out.println("2. [Alur 1] Tambah Stok Menu");
            System.out.println("3. [Alur 2] Buat Pesanan & Pembayaran Kasir");
            System.out.println("4. [Alur 3] Laporan Riwayat Transaksi & Omzet");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            String pilih = scanner.nextLine();
            try {
                switch (pilih) {
                    case "1":
                        tampilkanMenu();
                        break;
                    case "2":
                        restockMenu();
                        break;
                    case "3":
                        buatPesanan();
                        break;
                    case "4":
                        tampilkanLaporan();
                        break;
                    case "0":
                        jalan = false;
                        System.out.println("Terima kasih!");
                        break;
                    default:
                        System.out.println("Menu tidak tersedia.");
                }
            } catch (Exception e) {
                System.out.println("[PERINGATAN] " + e.getMessage());
            }
        }
    }

    private static void inisialisasiMenu() {
        kafe.tambahMenu(new Minuman("M01", "Kopi Susu Gula Aren", 18000, 30, "Regular", true));
        kafe.tambahMenu(new Minuman("M02", "Matcha Latte", 22000, 20, "Large", true));
        kafe.tambahMenu(new Makanan("F01", "Nasi Ayam Geprek", 20000, 15, "Level 3", 2000));
        kafe.tambahMenu(new Makanan("F02", "Roti Bakar Cokelat", 15000, 25, "Tidak Pedas", 1000));
    }

    private static void tampilkanMenu() {
        System.out.println("\n--- DAFTAR MENU (" + kafe.getAlamat() + ") ---");
        for (MenuItem m : kafe.getDaftarMenu()) {
            // Pembuktian Dynamic Dispatch pada MenuItem
            System.out.printf("[%s] %-22s | %-34s | Rp%,.0f | Stok: %d\n",
                    m.getKodeMenu(), m.getNamaMenu(), m.getDeskripsiVarian(),
                    m.hitungHargaJual(), m.getStok());
        }
    }

    private static void restockMenu() {
        tampilkanMenu();
        System.out.print("\nMasukkan Kode Menu: ");
        String kode = scanner.nextLine();
        MenuItem item = kafe.cariMenu(kode);
        if (item == null) {
            System.out.println("Menu tidak ditemukan.");
            return;
        }
        System.out.print("Jumlah stok tambahan: ");
        int tambah = Integer.parseInt(scanner.nextLine());
        item.tambahStok(tambah);
        System.out.println("Stok diperbarui! Sisa stok " + item.getNamaMenu() + ": " + item.getStok());
    }

    private static void buatPesanan() {
        System.out.print("Nama Pelanggan : ");
        String nama = scanner.nextLine();
        System.out.print("Nomor Meja     : ");
        int meja = Integer.parseInt(scanner.nextLine());
        System.out.print("Member Kafe? (y/n): ");
        boolean isMember = scanner.nextLine().equalsIgnoreCase("y");

        Pelanggan pelanggan = new Pelanggan(nama, meja, isMember);
        String id = String.format("ORD-%03d", nomorOrder++);
        Pesanan pesanan = new Pesanan(id, pelanggan);

        while (true) {
            tampilkanMenu();
            System.out.print("\nPilih Kode Menu (atau ketik 'BAYAR'): ");
            String kode = scanner.nextLine();
            if (kode.equalsIgnoreCase("BAYAR")) break;

            MenuItem menu = kafe.cariMenu(kode);
            if (menu == null) {
                System.out.println("Kode menu salah.");
                continue;
            }
            System.out.print("Jumlah porsi: ");
            int qty = Integer.parseInt(scanner.nextLine());
            pesanan.tambahItem(menu, qty);
            System.out.println("Berhasil ditambahkan ke pesanan.");
        }

        // Strategy Pattern untuk pemilihan diskon
        DiscountStrategy diskon = isMember ? new MemberDiscount(0.10) : new NoDiscount();
        double totalTagihan = pesanan.hitungTotalBayar(diskon);

        System.out.println("\n--- RINGKASAN TAGIHAN ---");
        System.out.println("Promo         : " + diskon.getNamaPromo());
        System.out.printf("Subtotal      : Rp%,.0f\n", pesanan.hitungSubtotal());
        System.out.printf("Total Bayar   : Rp%,.0f\n", totalTagihan);
        System.out.print("Masukkan Uang Tunai: Rp");
        double bayar = Double.parseDouble(scanner.nextLine());

        if (pesanan.selesaikanPembayaran(bayar, diskon)) {
            riwayatPesanan.add(pesanan);
            cetakStruk(pesanan, diskon);
        }
    }

    private static void cetakStruk(Pesanan p, DiscountStrategy diskon) {
        System.out.println("\n==========================================");
        System.out.println("          STRUK PEMBAYARAN KAFE           ");
        System.out.println("==========================================");
        System.out.println("No Order  : " + p.getIdPesanan() + " | Meja: " + p.getPelanggan().getNomorMeja());
        System.out.println("Pelanggan : " + p.getPelanggan().getNama());
        System.out.println("Promo     : " + diskon.getNamaPromo());
        System.out.println("------------------------------------------");
        for (DetailPesanan d : p.getItems()) {
            System.out.printf("- %s (%dx) = Rp%,.0f\n",
                    d.getMenu().getNamaMenu(), d.getJumlah(), d.getSubtotal());
        }
        System.out.println("------------------------------------------");
        System.out.printf("Total Bayar : Rp%,.0f\n", p.getTotalAkhir());
        System.out.printf("Kembalian   : Rp%,.0f\n", p.getKembalian());
        System.out.println("==========================================\n");
    }

    private static void tampilkanLaporan() {
        double totalOmzet = 0;
        System.out.println("\n=== LAPORAN PENJUALAN HARIAN ===");
        for (Pesanan p : riwayatPesanan) {
            if (p.isLunas()) {
                totalOmzet += p.getTotalAkhir();
                System.out.printf("- [%s] Meja %d (%s) -> Rp%,.0f\n",
                        p.getIdPesanan(), p.getPelanggan().getNomorMeja(),
                        p.getPelanggan().getNama(), p.getTotalAkhir());
            }
        }
        System.out.println("Total Transaksi : " + riwayatPesanan.size());
        System.out.printf("Total Omzet     : Rp%,.0f\n", totalOmzet);
    }
}
