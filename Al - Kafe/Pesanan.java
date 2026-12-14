import java.util.ArrayList;
import java.util.List;

public class Pesanan implements Payable {
    private String idPesanan;
    private Pelanggan pelanggan;
    // Composition: DetailPesanan hidup dan mati bersama Pesanan
    private List<DetailPesanan> items;
    private double totalAkhir;
    private double kembalian;
    private boolean lunas;

    public Pesanan(String idPesanan, Pelanggan pelanggan) {
        this.idPesanan = idPesanan;
        this.pelanggan = pelanggan;
        this.items = new ArrayList<>();
        this.lunas = false;
    }

    public String getIdPesanan() { return idPesanan; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public List<DetailPesanan> getItems() { return items; }
    public double getTotalAkhir() { return totalAkhir; }
    public double getKembalian() { return kembalian; }
    public boolean isLunas() { return lunas; }

    public void tambahItem(MenuItem menu, int qty) {
        menu.kurangiStok(qty);
        items.add(new DetailPesanan(menu, qty));
    }

    public double hitungSubtotal() {
        double sum = 0;
        for (DetailPesanan d : items) {
            sum += d.getSubtotal();
        }
        return sum;
    }

    @Override
    public double hitungTotalBayar(DiscountStrategy diskon) {
        double sub = hitungSubtotal();
        // Dynamic Dispatch ke NoDiscount / MemberDiscount
        double potongan = diskon.hitungPotongan(sub);
        return sub - potongan;
    }

    @Override
    public boolean selesaikanPembayaran(double uangDibayar, DiscountStrategy diskon) {
        if (items.isEmpty()) {
            throw new IllegalStateException("Pesanan masih kosong!");
        }
        double tagihan = hitungTotalBayar(diskon);
        if (uangDibayar < tagihan) {
            throw new IllegalArgumentException("Uang pembayaran kurang dari total tagihan!");
        }
        this.totalAkhir = tagihan;
        this.kembalian = uangDibayar - tagihan;
        this.lunas = true;
        return true;
    }
}
