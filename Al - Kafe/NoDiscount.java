public class NoDiscount implements DiscountStrategy {
    @Override
    public String getNamaPromo() {
        return "Reguler (Tanpa Diskon)";
    }

    @Override
    public double hitungPotongan(double subtotal) {
        return 0.0;
    }
}
