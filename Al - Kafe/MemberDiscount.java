public class MemberDiscount implements DiscountStrategy {
    private double persentase;

    public MemberDiscount(double persentase) {
        this.persentase = persentase;
    }

    @Override
    public String getNamaPromo() {
        return "Member Kafe (" + (int)(persentase * 100) + "%)";
    }

    @Override
    public double hitungPotongan(double subtotal) {
        return subtotal * persentase;
    }
}
