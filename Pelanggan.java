// Class Pelanggan (Encapsulation: atribut private + getter/setter)
public class Pelanggan {
    private String id;
    private String nama;
    private String noHp;

    public Pelanggan(String id, String nama, String noHp) {
        this.id = id;
        setNama(nama);
        setNoHp(noHp);
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama != null && !nama.isEmpty()) {
            this.nama = nama;
        }
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        if (noHp != null && !noHp.isEmpty()) {
            this.noHp = noHp;
        }
    }
}
