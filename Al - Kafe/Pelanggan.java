public class Pelanggan {
    private String nama;
    private int nomorMeja;
    private boolean member;

    public Pelanggan(String nama, int nomorMeja, boolean member) {
        this.nama = nama;
        this.nomorMeja = nomorMeja;
        this.member = member;
    }

    public String getNama() { return nama; }
    public int getNomorMeja() { return nomorMeja; }
    public boolean isMember() { return member; }
}
