public interface DiscountStrategy {
    String getNamaPromo();
    double hitungPotongan(double subtotal);
}
