// Implementasi Notifikasi: menampilkan pesan ke konsol
public class NotifikasiKonsol implements Notifikasi {
    @Override
    public void kirim(Pelanggan pelanggan, String pesan) {
        System.out.println("[NOTIFIKASI ke " + pelanggan.getNama() + " - " + pelanggan.getNoHp() + "]: " + pesan);
    }
}
