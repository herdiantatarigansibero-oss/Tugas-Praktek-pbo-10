import java.io.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class GuildSystem {
    public static void main(String[] args) {
        String fileName = "guild_data.dat";
        // Menggunakan Logger agar lebih standar dibanding printStackTrace
        Logger logger = Logger.getLogger(GuildSystem.class.getName());

        // --- PROSES SAVE ---
        ArrayList<Member> guildList = new ArrayList<>();
        guildList.add(new Member("G001", "Aragorn"));
        guildList.add(new Member("G002", "Legolas"));
        guildList.add(new Member("G003", "Gimli"));

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(guildList);
            System.out.println("Data berhasil disimpan ke " + fileName);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Gagal menyimpan data", e);
        }

        // --- PROSES LOAD ---
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            
            // // DOWNCASTING: Mengubah tipe umum 'Object' menjadi 'ArrayList<Member>'
            // // agar kita bisa mengakses koleksi objek Member yang tersimpan.
            @SuppressWarnings("unchecked")
            ArrayList<Member> loadedList = (ArrayList<Member>) ois.readObject();
            
            System.out.println("\nData Member Guild hasil load:");
            for (Member m : loadedList) {
                System.out.println(m);
            }
        } catch (IOException | ClassNotFoundException e) {
            logger.log(Level.SEVERE, "Gagal memuat data", e);
        }
    }
}