import java.sql.Connection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Connection conn = KoneksiDB.getConnection();

        System.out.println("=== INPUT DATA BARANG ===");
        System.out.print("ID Barang   : ");
        String idBarang = input.nextLine();
        System.out.print("Nama Barang : ");
        String namaBarang = input.nextLine();
        System.out.print("Harga       : ");
        double harga = input.nextDouble();
        System.out.print("Stok        : ");
        int stok = input.nextInt();
        input.nextLine(); // buang newline

        Barang barang = new Barang(idBarang, namaBarang, harga, stok);
        System.out.println("Data barang berhasil disimpan!");
        System.out.println();
        barang.tampilkanBarang();
        System.out.println();

        Barang roti = new Barang("BRG002", "Roti", 5000, 30);

        System.out.println("=== TRANSAKSI PENJUALAN ===");
        System.out.print("Kode Member (kosong jika non member): ");
        String kodeMember = input.nextLine().trim();

        System.out.print("Pilih Paket Bundling? (Y/N): ");
        String pilihPaket = input.nextLine().trim();

        double totalBelanja = 0;
        double diskon = 0;
        double totalBayar = 0;
        String namaPaket = "-";

        if (pilihPaket.equalsIgnoreCase("Y")) {
            System.out.println("Pilih Paket: 1. Hemat Sehat (Aqua + Roti) - Rp 8.000");
            System.out.print("Pilihan Paket: ");
            int paket = input.nextInt();
            input.nextLine();

            if (paket == 1) {
                namaPaket = "Hemat Sehat (Aqua + Roti)";
                totalBelanja = 8000;
                // Kurangi stok barang paket
                barang.kurangiStok(1);
                roti.kurangiStok(1);
            } else {
                System.out.println("Paket tidak tersedia, transaksi dibatalkan.");
                input.close();
                return;
            }
        } else {
            System.out.print("Jumlah Beli: ");
            int jumlah = input.nextInt();
            input.nextLine();
            totalBelanja = barang.getHarga() * jumlah;
            barang.kurangiStok(jumlah);
            namaPaket = barang.getNamaBarang() + " x " + jumlah;
        }

        boolean isMember = !kodeMember.isEmpty();

        if (isMember) {
            
            PenjualanMember pm = new PenjualanMember(kodeMember, totalBelanja);
            pm.prosesTransaksi();
            diskon = pm.getDiskonMember();
            totalBayar = pm.getTotalBayar();
        } else {
            System.out.println("Total Belanja : Rp " + (int) totalBelanja);
            totalBayar = totalBelanja;
            System.out.println("Total Bayar   : Rp " + (int) totalBayar);
        }

        System.out.print("Metode Bayar  : ");
        String metodeBayar = input.nextLine();
        System.out.print("Bayar         : Rp ");
        double bayar = input.nextDouble();
        double kembalian = bayar - totalBayar;

        String tanggal = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        System.out.println();
        System.out.println("=== STRUK TRANSAKSI ===");
        System.out.println("Tanggal     : " + tanggal);
        System.out.println("Paket/Barang: " + namaPaket);
        if (isMember) System.out.println("Member      : " + kodeMember);
        System.out.println("Total       : Rp " + (int) totalBelanja);
        System.out.println("Diskon      : Rp " + (int) diskon);
        System.out.println("Total Bayar : Rp " + (int) totalBayar);
        System.out.println("Bayar       : Rp " + (int) bayar);
        System.out.println("Kembalian   : Rp " + (int) kembalian);
        System.out.println("Metode Bayar: " + metodeBayar);
        System.out.println("Terima kasih telah berbelanja!");
        System.out.println();
        System.out.println("Sisa Stok " + barang.getNamaBarang() + " : " + barang.getStok());

        if (conn != null) {
            try { conn.close(); } catch (Exception e) { /* abaikan */ }
        }
        input.close();
    }
}
