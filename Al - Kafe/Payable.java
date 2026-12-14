public interface Payable {
    double hitungTotalBayar(DiscountStrategy diskon);
    boolean selesaikanPembayaran(double uangDibayar, DiscountStrategy diskon);
}
