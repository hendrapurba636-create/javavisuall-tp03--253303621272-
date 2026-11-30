
package view;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

import com.unpri.charactermanager.model.CharacterType;

public class AppTheme {

    // WARNA
    public static final Color BG_MAIN = new Color(25, 25, 45);
    public static final Color BG_CARD = new Color(45, 45, 70);
    public static final Color TEXT_WHITE = Color.WHITE;
    public static final Color GOLD = new Color(255, 215, 0);
    public static final Color ERROR = Color.decode("#ff7675");
    public static final Color SUCCESS = Color.decode("#55efc4");

    // FONT
    public static final Font TITLE_FONT =
            new Font("SansSerif", Font.BOLD, 22);

    public static final Font NORMAL_FONT =
            new Font("SansSerif", Font.PLAIN, 14);

    public static final Font BOLD_FONT =
            new Font("SansSerif", Font.BOLD, 14);

    // BORDER
    public static final Border CARD_BORDER =
            BorderFactory.createEmptyBorder(10, 10, 10, 10);

    // BATAS LEVEL
    public static final int HIGH_LEVEL = 5;

    // WARNA BERDASARKAN ROLE
    public static Color colorFor(CharacterType type) {

        switch (type) {
            case WARRIOR:
                return new Color(180, 65, 65);

            case MAGE:
                return new Color(90, 90, 180);

            case ARCHER:
                return new Color(50, 140, 90);

            case HEALER:
                return new Color(180, 140, 70);

            default:
                return BG_CARD;
        }
    }

    private AppTheme() {
    }
}
