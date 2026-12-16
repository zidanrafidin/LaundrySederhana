// Implementasi 2 MetodePembayaran: QRIS
public class BayarQRIS implements MetodePembayaran {
    private String kodeRef;

    public BayarQRIS(String kodeRef) {
        this.kodeRef = kodeRef;
    }

    @Override
    public boolean bayar(double total) {
        System.out.println("Pembayaran QRIS berhasil (Ref: " + kodeRef + ") sebesar Rp " + (int) total);
        return true;
    }

    @Override
    public String getNamaMetode() {
        return "QRIS";
    }
}
