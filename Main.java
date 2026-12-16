import java.util.Scanner;

// Class Main: menu sederhana di konsol untuk menjalankan aplikasi laundry
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LaundryManager app = new LaundryManager(new NotifikasiKonsol());

        // Data awal
        app.tambahLayanan(new LayananKiloan("L1", "Cuci Komplit Kiloan", 7000));
        app.tambahLayanan(new LayananSatuan("L2", "Cuci Bed Cover", 20000, 5000));
        app.tambahPelanggan(new Pelanggan("P1", "Andi", "08123456789"));
        app.tambahPelanggan(new Pelanggan("P2", "Rina", "08567891234"));

        int pilih = -1;
        while (pilih != 0) {
            System.out.println("\n=== LAUNDRY SEDERHANA ===");
            System.out.println("1. Lihat Layanan & Pelanggan");
            System.out.println("2. Tambah Pelanggan");
            System.out.println("3. Buat Order Laundry");
            System.out.println("4. Update Status Cucian");
            System.out.println("5. Bayar & Cetak Struk");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = Integer.parseInt(input.nextLine());

            if (pilih == 1) {
                app.tampilkanLayanan();
                app.tampilkanPelanggan();
            } else if (pilih == 2) {
                String id = "P" + (app.getJumlahPelanggan() + 1);
                System.out.print("Nama  : ");
                String nama = input.nextLine();
                System.out.print("No HP : ");
                String hp = input.nextLine();
                app.tambahPelanggan(new Pelanggan(id, nama, hp));
                System.out.println("Pelanggan " + id + " berhasil ditambah!");
            } else if (pilih == 3) {
                app.tampilkanPelanggan();
                System.out.print("Masukkan ID Pelanggan: ");
                Pelanggan p = app.cariPelanggan(input.nextLine());
                if (p == null) {
                    System.out.println("Pelanggan tidak ditemukan.");
                } else {
                    OrderLaundry order = app.buatOrder(p);
                    String lagi = "y";
                    while (lagi.equalsIgnoreCase("y")) {
                        app.tampilkanLayanan();
                        System.out.print("Kode Layanan: ");
                        Layanan l = app.cariLayanan(input.nextLine());
                        if (l != null) {
                            System.out.print("Jumlah (" + l.getSatuan() + "): ");
                            double jml = Double.parseDouble(input.nextLine());
                            order.tambahItem(new ItemOrder(l, jml));
                        } else {
                            System.out.println("Layanan tidak ditemukan.");
                        }
                        System.out.print("Tambah item lagi? (y/n): ");
                        lagi = input.nextLine();
                    }
                    order.cetakStruk();
                }
            } else if (pilih == 4) {
                app.tampilkanOrder();
                System.out.print("Kode Order: ");
                String kode = input.nextLine();
                System.out.print("Status baru (DICUCI / SIAP_DIAMBIL): ");
                String status = input.nextLine();
                app.ubahStatus(kode, status);
            } else if (pilih == 5) {
                app.tampilkanOrder();
                System.out.print("Kode Order yang dibayar: ");
                String kode = input.nextLine();
                OrderLaundry o = app.cariOrder(kode);
                if (o != null) {
                    System.out.println("Total: Rp " + (int) o.hitungTotal());
                    System.out.print("Metode (1. Tunai, 2. QRIS): ");
                    int m = Integer.parseInt(input.nextLine());
                    if (m == 1) {
                        System.out.print("Uang tunai: ");
                        double uang = Double.parseDouble(input.nextLine());
                        app.bayarOrder(kode, new BayarTunai(uang));
                    } else {
                        app.bayarOrder(kode, new BayarQRIS("QR-" + kode));
                    }
                } else {
                    System.out.println("Order tidak ditemukan.");
                }
            }
        }
        System.out.println("Program selesai.");
        input.close();
    }
}
