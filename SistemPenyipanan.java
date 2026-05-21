import java.io.*;
import java.util.ArrayList;

public class SistemPenyipanan {

    private static final String NAMA_FILE = "savegame_rpg.dat";

    public static void simpanGame(ArrayList<Musuh> dataMonster) {
        try{
            FileOutputStream fileOut = new FileOutputStream(NAMA_FILE);
            ObjectOutputStream out = new ObjectOutputStream(fileOut);

            out.writeObject(dataMonster);
            out.close();
            fileOut.close();

            System.out.println("[SISTEM] progress permainan berhasil disimpan!");
        } catch (IOException e) {
            System.out.println("[SISTEM] Gagal menyimpan progress permainan: " + e.getMessage());
        }
    }

        public static ArrayList<Musuh> loadGame() {
            ArrayList<Musuh> dataTermuat = new ArrayList<>();
            try {
                FileInputStream fileln = new FileInputStream(NAMA_FILE);
                ObjectInputStream objectln = new ObjectInputStream(fileln);

                dataTermuat = (ArrayList<Musuh>) objectln.readObject();

                objectln.close();
                fileln.close();
                System.out.println("[SISTEM] progress permainan berhasil dimuat!");
            }
            catch (IOException | ClassNotFoundException i) {
                System.out.println("[SISTEM] Gagal memuat progress permainan: " + i.getMessage());
            }
            return dataTermuat;
        }
}

    
    