
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

public class Main {

    public static void main(String[] args) {

        CharacterManager manager = new CharacterManager();

        System.out.println("======================================");
        System.out.println("       CHARACTER MANAGER - TP5");
        System.out.println("======================================");

        // 1. TAMBAH KARAKTER
        System.out.println("\n--- 1. TAMBAH KARAKTER ---");

        manager.addCharacter(new Character("Arjuna", CharacterType.WARRIOR, 5, 150, 40));
        manager.addCharacter(new Character("Merlin", CharacterType.MAGE, 3, 130, 35));
        manager.addCharacter(new Character("Athena", CharacterType.ARCHER, 4, 140, 38));
        manager.addCharacter(new Character("Bima", CharacterType.WARRIOR, 7, 170, 50));
        manager.addCharacter(new Character("Luna", CharacterType.MAGE, 6, 160, 45));
        manager.addCharacter(new Character("Thor", CharacterType.HEALER, 1, 100, 20));

        for (Character character : manager.getAllCharacters()) {
            System.out.println(character);
        }

        System.out.println("Total karakter: " + manager.getTotalCharacters());

        // 2. UJI NAMA DUPLIKAT
        System.out.println("\n--- 2. UJI NAMA DUPLIKAT ---");

        boolean duplicate = manager.addCharacter(
                new Character("Arjuna", CharacterType.WARRIOR)
        );

        System.out.println("Tambah Arjuna kedua: " +
                (duplicate ? "DITERIMA" : "DITOLAK"));

        System.out.println("Total karakter: " + manager.getTotalCharacters());

        // 3. UJI PENCARIAN
        System.out.println("\n--- 3. UJI PENCARIAN ---");

        Character found = manager.findByName("Merlin");

        System.out.println(found != null
                ? "Karakter ditemukan: " + found
                : "Karakter tidak ditemukan.");

        // 4. UJI RATA-RATA LEVEL
        System.out.println("\n--- 4. RATA-RATA LEVEL ---");

        System.out.println("Rata-rata level: " + manager.getAverageLevel());

        // 5. UJI PENCARIAN BERDASARKAN TIPE
        System.out.println("\n--- 5. PENCARIAN BERDASARKAN TIPE ---");

        for (Character character : manager.findByType(CharacterType.WARRIOR)) {
            System.out.println(character.getName());
        }

        // 6. UJI FITUR ANALITIK BARU
        System.out.println("\n--- 6. JUMLAH KARAKTER PER TIPE ---");

        System.out.println("WARRIOR: " +
                manager.countByType(CharacterType.WARRIOR));

        System.out.println("MAGE: " +
                manager.countByType(CharacterType.MAGE));

        System.out.println("ARCHER: " +
                manager.countByType(CharacterType.ARCHER));

        System.out.println("HEALER: " +
                manager.countByType(CharacterType.HEALER));

        // 7. UJI DEFENSIVE COPY
        System.out.println("\n--- 7. UJI DEFENSIVE COPY ---");

        java.util.ArrayList<Character> copy = manager.getAllCharacters();

        System.out.println("Jumlah karakter asli sebelum copy diubah: "
                + manager.getTotalCharacters());

        copy.clear();

        System.out.println("Jumlah karakter asli setelah copy dihapus: "
                + manager.getTotalCharacters());

        System.out.println("Daftar asli tetap aman.");

        // 8. UJI EQUALS
        System.out.println("\n--- 8. UJI EQUALS ---");

        Character a = new Character("Arjuna", CharacterType.WARRIOR);
        Character b = new Character("arjuna", CharacterType.WARRIOR);

        System.out.println("a.equals(b): " + a.equals(b));
        System.out.println("a == b: " + (a == b));

        // 9. UJI REFERENCE
        System.out.println("\n--- 9. UJI REFERENCE ---");

        Character c = new Character("Gatotkaca", CharacterType.WARRIOR);
        Character d = c;

        d.setLevel(8);

        System.out.println("Level c setelah d.setLevel(8): " + c.getLevel());
        System.out.println("c == d: " + (c == d));

        // 10. UJI STATIC
        System.out.println("\n--- 10. UJI STATIC ---");

        System.out.println("Total objek Character dibuat: "
                + Character.getTotalCharacterCreated());

        // 11. UJI PENGHAPUSAN
        System.out.println("\n--- 11. UJI PENGHAPUSAN ---");

        boolean removed = manager.removeCharacter("Thor");

        System.out.println("Thor berhasil dihapus: " +
                (removed ? "YA" : "TIDAK"));

        System.out.println("Total karakter setelah penghapusan: "
                + manager.getTotalCharacters());

        // 12. UJI LIST KOSONG
        System.out.println("\n--- 12. UJI RATA-RATA LIST KOSONG ---");

        CharacterManager emptyManager = new CharacterManager();

        System.out.println("Rata-rata level list kosong: "
                + emptyManager.getAverageLevel());

        System.out.println("\n======================================");
        System.out.println("       PENGUJIAN TP5 SELESAI");
        System.out.println("======================================");
    }
}
