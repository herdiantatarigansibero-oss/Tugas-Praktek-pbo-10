import java.io.Serializable;

public class Member implements Serializable {
    private static final long serialVersionUID = 1L;
    // Menambahkan 'final' karena nilai ini tidak akan berubah setelah dibuat
    private final String id;
    private final String nama;

    public Member(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nama: " + nama;
    }
}