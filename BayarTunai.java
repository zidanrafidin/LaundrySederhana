// Implementasi 1 MetodePembayaran: Tunai
public class BayarTunai implements MetodePembayaran {
    private double uangBayar;

    public BayarTunai(double uangBayar) {
        this.uangBayar = uangBayar;
    }

    @Override
    public boolean bayar(double total) {
        if (uangBayar < total) {
            System.out.println("Pembayaran gagal! Uang kurang Rp " + (int) (total - uangBayar));
            return false;
        }
        double kembalian = uangBayar - total;
        System.out.println("Pembayaran Tunai berhasil. Kembalian: Rp " + (int) kembalian);
        return true;
    }

    @Override
    public String getNamaMetode() {
        return "Tunai";
    }
}
