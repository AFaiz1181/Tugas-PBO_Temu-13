public class PenjualanMember implements Transaksi {
    private String kodeMember;
    private Barang barang;
    private int jumlah;
    private double totalBelanja;
    private double diskonMember;
    private double totalBayar;
    private static final double PERSEN_DISKON_MEMBER = 0.10; // 10%

    public PenjualanMember(String kodeMember, Barang barang, int jumlah) {
        this.kodeMember = kodeMember;
        this.barang = barang;
        this.jumlah = jumlah;
    }

    public PenjualanMember(String kodeMember, double totalBelanja) {
        this.kodeMember = kodeMember;
        this.totalBelanja = totalBelanja;
    }

    public double getTotalBelanja() { return totalBelanja; }
    public double getDiskonMember() { return diskonMember; }
    public double getTotalBayar() { return totalBayar; }
    public String getKodeMember() { return kodeMember; }

    @Override
    public void prosesTransaksi() {
        if (barang != null) {
            if (jumlah > barang.getStok()) {
                System.out.println("Transaksi gagal! Stok tidak mencukupi.");
                return;
            }
            totalBelanja = barang.getHarga() * jumlah;
            barang.kurangiStok(jumlah);
        }
        diskonMember = totalBelanja * PERSEN_DISKON_MEMBER;
        totalBayar = totalBelanja - diskonMember;
        System.out.println("=== TRANSAKSI MEMBER ===");
        System.out.println("Kode Member : " + kodeMember);
        if (barang != null) {
            System.out.println("Barang      : " + barang.getNamaBarang());
            System.out.println("Jumlah      : " + jumlah);
        }
        System.out.println("Total Belanja : Rp " + (int) totalBelanja);
        System.out.println("Diskon Member : Rp " + (int) diskonMember);
        System.out.println("Total Bayar   : Rp " + (int) totalBayar);
    }
}
