public class PenjualanReguler implements Transaksi {
    protected Barang barang;
    protected int jumlah;
    protected double totalBelanja;

    public PenjualanReguler(Barang barang, int jumlah) {
        this.barang = barang;
        this.jumlah = jumlah;
    }

    public double getTotalBelanja() { return totalBelanja; }
    public Barang getBarang() { return barang; }
    public int getJumlah() { return jumlah; }

    @Override
    public void prosesTransaksi() {
        if (jumlah > barang.getStok()) {
            System.out.println("Transaksi gagal! Stok tidak mencukupi.");
            return;
        }
        totalBelanja = barang.getHarga() * jumlah;
        barang.kurangiStok(jumlah);
        System.out.println("=== TRANSAKSI REGULER ===");
        System.out.println("Barang      : " + barang.getNamaBarang());
        System.out.println("Jumlah      : " + jumlah);
        System.out.println("Total Bayar : Rp " + (int) totalBelanja);
    }
}
