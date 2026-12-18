import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        CharacterManager manager = new CharacterManager();

        System.out.println("=== A. CRUD ===");
        System.out.println("Tambah Arthur : " + manager.addCharacter(new Character("Arthur", CharacterType.WARRIOR, 5)));
        System.out.println("Tambah Merlin : " + manager.addCharacter(new Character("Merlin", CharacterType.MAGE, 7)));
        System.out.println("Tambah Robin  : " + manager.addCharacter(new Character("Robin", CharacterType.ARCHER, 3)));
        System.out.println("Tambah Arthur lagi (duplikat), hasil: "
                + manager.addCharacter(new Character("arthur", CharacterType.MAGE, 9)) + " -> DITOLAK");
        System.out.println("Total karakter : " + manager.getTotalCharacters());
        System.out.println("findByName(Merlin) : " + manager.findByName("Merlin"));
        System.out.println("findByName(Zed)    : " + manager.findByName("Zed"));
        System.out.println("Hapus Robin : " + manager.removeCharacter("Robin"));
        System.out.println("Total setelah hapus : " + manager.getTotalCharacters());

        System.out.println("\n=== A. Eksperimen defensive copy ===");
        ArrayList<Character> copy = manager.getAllCharacters();
        copy.clear();
        System.out.println("Ukuran salinan setelah clear() : " + copy.size());
        System.out.println("Total di manager (harus tetap) : " + manager.getTotalCharacters());

        System.out.println("\n=== Eksperimen reference ===");
        Character a = new Character("Lancelot", CharacterType.WARRIOR, 4);
        Character b = a;
        b.setLevel(8);
        System.out.println("a.getLevel() = " + a.getLevel());
        System.out.println("a == b       = " + (a == b));
        Character c = new Character(a);   // salinan independen
        c.setLevel(1);
        System.out.println("Setelah copy, c.setLevel(1): a=" + a.getLevel() + ", c=" + c.getLevel());
        System.out.println("a == c = " + (a == c) + ", a.equals(c) = " + a.equals(c));

        System.out.println("\n=== B. Mini-Challenge ===");
        CharacterManager empty = new CharacterManager();
        System.out.println("Rata-rata level (list kosong) : " + empty.getAverageLevel());
        manager.addCharacter(new Character("Gwen", CharacterType.MAGE, 11));
        System.out.println("Rata-rata level (Arthur 5, Merlin 7, Gwen 11) : " + manager.getAverageLevel());
        System.out.println("findByType(MAGE)   : " + manager.findByType(CharacterType.MAGE));
        System.out.println("findByType(ARCHER) : " + manager.findByType(CharacterType.ARCHER));

        System.out.println("\n=== C. renameCharacter ===");
        System.out.println("Rename Arthur -> King Arthur : " + manager.renameCharacter("Arthur", "King Arthur"));
        System.out.println("Rename Gwen -> Merlin (bentrok) : " + manager.renameCharacter("Gwen", "Merlin"));
        System.out.println("Rename Zed -> Neo (tidak ada)  : " + manager.renameCharacter("Zed", "Neo"));
        System.out.println("Daftar akhir : " + manager.getAllCharacters());

        System.out.println("\nTotal Character dibuat (static) : " + Character.getTotalCharacterCreated());
    }
}
