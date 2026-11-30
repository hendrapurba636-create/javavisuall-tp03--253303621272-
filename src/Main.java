
import view.MainWindow;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        CharacterManager manager = new CharacterManager();

        // Data karakter awal
        manager.addCharacter(
                new Character("Arjuna", CharacterType.WARRIOR, 5, 150, 40));

        manager.addCharacter(
                new Character("Merlin", CharacterType.MAGE, 3, 130, 35));

        manager.addCharacter(
                new Character("Athena", CharacterType.ARCHER, 4, 140, 38));

        manager.addCharacter(
                new Character("Bima", CharacterType.WARRIOR, 7, 170, 50));

        manager.addCharacter(
                new Character("Luna", CharacterType.MAGE, 6, 160, 45));

        manager.addCharacter(
                new Character("Thor", CharacterType.HEALER, 1, 100, 20));

        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow(manager);
            window.setVisible(true);
        });
    }
}
