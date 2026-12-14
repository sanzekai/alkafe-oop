public class Main {
    public static void main(String[] args) {
        Menu nasiGoreng = new Menu("M01", "Nasi Goreng", 25000);
        Menu mieAyam = new Menu("M02", "Mie Ayam", 20000);
        Menu esTeh = new Menu("M03", "Es Teh", 5000);

        Pesanan pesanan = new Pesanan("P001");
        pesanan.tambahDetail(new DetailPesanan(nasiGoreng, 2));
        pesanan.tambahDetail(new DetailPesanan(mieAyam, 1));
        pesanan.tambahDetail(new DetailPesanan(esTeh, 3));

        pesanan.tampilkanStruk();
    }
}
