import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ArenaPertarunganDinamis {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Musuh> gelombangMonster = new ArrayList<>();
        gelombangMonster.add(new Slime());
        gelombangMonster.add(new Naga());
        gelombangMonster.add(new Zombie());

        System.out.println("======================================");
        System.out.println("      ARENA RPG: GELOMBANG MONSTER");
        System.out.println("======================================\n");
        System.out.println("AWAS! Sekelompok monster menghadang Anda!");

        boolean isBermain = true;
      //loop berjalan selama arraylist tidak kosong
        while (isBermain && !gelombangMonster.isEmpty()) {

            System.out.println("\n--- STATUS MONSTER ---");
      // menggunakan  .size() sebagai pengganti ,length
            for (int i = 0; i < gelombangMonster.size(); i++) {
                Musuh m = gelombangMonster.get(i);
                System.out.println((i + 1) + ". " + m.namaMusuh +" (HP: " + m.healthPoint + ")");
            }
            System.out.println("---------------------------------------");

            System.out.println("8. [SAVE GAME] Simpan progress permainan");

            System.out.println("9. [LOAD GAME] Muat progress sebelumnya");

            System.out.println("0. Kabur dari pertarungan");

            System.out.print("\nPilih target monster (1-" + gelombangMonster.size() + ") atau aksi lainnya: ");

        try {

            int pilihanTarget = input.nextInt();

            // Kabur
            if (pilihanTarget == 0) {
                System.out.println("Anda lari terbirit-birit dari arena...");
                isBermain = false;
                continue;
            }
             else if (pilihanTarget == 8) {
                try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("savegame_rpg.dat"))) {

                    oos.writeObject(gelombangMonster);
                    System.out.println(">>>>BERHASIL: progress permainan berhasil disimpan!<<<<");

                } catch (IOException e) {
                    System.out.println(">>>>GAGAL: Tidak dapat menyimpan progress permainan: " + e.getMessage() + "<<<<");
                }
                continue;
            } else if (pilihanTarget == 9) {
                try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("savegame_rpg.dat"))) {
                    gelombangMonster = (ArrayList<Musuh>) ois.readObject();
                    System.out.println(">>>>BERHASIL: progress permainan berhasil dimuat!<<<<");
                } catch (FileNotFoundException e) {
                    System.out.println(">>>>GAGAL: File save game belum ada. Silakan save game terlebih dahulu<<<<");
                } catch (IOException | ClassNotFoundException e) {
                    System.out.println(">>>>GAGAL: Terjadi kesalahan saat membaca file save: " + e.getMessage() + "<<<<");
                }
                continue;
            }

            // Validasi input
            if (pilihanTarget < 1 || pilihanTarget > gelombangMonster.size()) {
                System.out.println("Pilihan tidak valid! Anda membuang giliran.");
                continue;
            }

            int indeksMonster = pilihanTarget - 1;
            Musuh target = gelombangMonster.get(indeksMonster);

            System.out.println("Masukan kekuatan serangan Anda (10-100): ");

            int power = input.nextInt();

            if (power < 10 || power > 100) {
                throw new SeranganTidakValidException("Serangan tidak valid! Kekuatan serangan harus antara 10 dan 100.");
            }

            System.out.println("\n>>> HASIL SERANGAN ANDA <<<");
            target.terimaDamage(power);

            // Damage pemain

            if (target.healthPoint <= 0) {
                System.out.println(target.namaMusuh +" hancur menjadi debu");

            if (target instanceof BisaLoot) {
                BisaLoot Loot =(BisaLoot) target;
                Loot.jatuhkanLoot();
            }
            gelombangMonster.remove(indeksMonster);
        }

    } catch (Exception e) {

        System.out.println("Terjadi kesalahan input, silakan coba lagi.");
        input.nextLine();
        continue;

    } 

    if(gelombangMonster.isEmpty()){
        System.out.println("SELAMAT! semua monster telah dibersihkann dari arena!");
        break;

    }   
            // Giliran monster menyerang
            System.out.println("\n<<< GILIRAN MONSTER MEMBALAS >>>");

            for (int i = 0; i < gelombangMonster.size(); i++) {

                if (gelombangMonster.get(i).healthPoint > 0) {

                    Musuh monsterAktif = gelombangMonster.get(i);

                    monsterAktif.suaraKhas();

                    if (monsterAktif instanceof BisaTerbang) {

                        System.out.println(
                            "[PERINGATAN! SERANGAN UDARA TERDETEKSI]"
                        );

                        BisaTerbang monsterTerbang =
                            (BisaTerbang) monsterAktif;

                        monsterTerbang.lepasLandas();
                        monsterTerbang.seranganUdara();

                    } else {

                        monsterAktif.seranganPemain();
                    }
                }
            }

            // Cek semua monster mati
            boolean semuaMati = true;

            for (int i = 0; i < gelombangMonster.size(); i++) {

                if (gelombangMonster.get(i).healthPoint > 0) {
                    semuaMati = false;
                    break;
                }
            }

            if (semuaMati) {
                System.out.println(
                    "\nSELAMAT! Anda telah mengalahkan semua monster!"
                );
                isBermain = false;
            }

            System.out.println("------------------------------------");
        }

        input.close();
        System.out.println("Permainan Berakhir.");
    }
}