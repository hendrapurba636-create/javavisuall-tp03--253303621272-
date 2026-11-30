
package view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.*;
import java.awt.*;
import java.util.Locale;

public class MainWindow extends JFrame {

    private final CharacterManager manager;

    private JPanel cardsPanel;
    private JLabel countLabel;
    private JLabel statusLabel;

    public MainWindow(CharacterManager manager) {

        super("Character Manager v0.6");

        this.manager = manager;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(AppTheme.BG_MAIN);

        initComponents();

        setMinimumSize(new Dimension(560, 380));
        pack();
        setLocationRelativeTo(null);
    }

    private void initComponents() {

        // HEADER
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(AppTheme.BG_CARD);
        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel titleLabel = new JLabel("CHARACTER MANAGER v0.6");
        titleLabel.setFont(AppTheme.TITLE_FONT);
        titleLabel.setForeground(AppTheme.TEXT_WHITE);

        countLabel = new JLabel("Total Karakter: 0");
        countLabel.setFont(AppTheme.BOLD_FONT);
        countLabel.setForeground(AppTheme.GOLD);

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(countLabel, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // FORM INPUT
        CharacterFormPanel formPanel =
                new CharacterFormPanel(manager, this::refreshList);

        add(formPanel, BorderLayout.WEST);

        // DAFTAR KARAKTER
        cardsPanel = new JPanel();
        cardsPanel.setLayout(
                new BoxLayout(cardsPanel, BoxLayout.Y_AXIS)
        );
        cardsPanel.setBackground(AppTheme.BG_MAIN);
        cardsPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        JScrollPane scrollPane = new JScrollPane(cardsPanel);
        scrollPane.setPreferredSize(new Dimension(460, 280));
        scrollPane.setBorder(AppTheme.CARD_BORDER);

        add(scrollPane, BorderLayout.CENTER);

        // LEGEND ROLE
        JPanel legendPanel = new JPanel();
        legendPanel.setLayout(
                new BoxLayout(legendPanel, BoxLayout.Y_AXIS)
        );
        legendPanel.setBackground(AppTheme.BG_CARD);
        legendPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        JLabel legendTitle = new JLabel("Keterangan Role");
        legendTitle.setFont(AppTheme.BOLD_FONT);
        legendTitle.setForeground(AppTheme.TEXT_WHITE);

        legendPanel.add(legendTitle);
        legendPanel.add(Box.createVerticalStrut(10));

        for (com.unpri.charactermanager.model.CharacterType type
                : com.unpri.charactermanager.model.CharacterType.values()) {

            JLabel roleLabel = new JLabel("● " + type);
            roleLabel.setForeground(AppTheme.colorFor(type));
            roleLabel.setFont(AppTheme.BOLD_FONT);

            legendPanel.add(roleLabel);
            legendPanel.add(Box.createVerticalStrut(8));
        }

        add(legendPanel, BorderLayout.EAST);

        // STATUS
        statusLabel = new JLabel("Aplikasi siap digunakan");
        statusLabel.setFont(AppTheme.NORMAL_FONT);
        statusLabel.setForeground(AppTheme.TEXT_WHITE);
        statusLabel.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        );

        add(statusLabel, BorderLayout.SOUTH);

        refreshList();
    }

    // MEMPERBARUI DAFTAR KARAKTER
    private void refreshList() {

        cardsPanel.removeAll();

        for (Character c : manager.getAllCharacters()) {

            JPanel characterCard = new JPanel(new BorderLayout());
            characterCard.setBackground(
                    AppTheme.colorFor(c.getType())
            );
            characterCard.setOpaque(true);
            characterCard.setBorder(AppTheme.CARD_BORDER);
            characterCard.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel nameLabel = new JLabel(
                    c.getName() + " - " + c.getType()
            );
            nameLabel.setFont(AppTheme.BOLD_FONT);
            nameLabel.setForeground(AppTheme.TEXT_WHITE);

            JLabel levelLabel = new JLabel(
                    "Level: " + c.getLevel()
            );

            levelLabel.setFont(AppTheme.NORMAL_FONT);

            if (c.getLevel() >= AppTheme.HIGH_LEVEL) {
                levelLabel.setForeground(AppTheme.GOLD);
            } else {
                levelLabel.setForeground(AppTheme.TEXT_WHITE);
            }

            JLabel detailLabel = new JLabel(
                    "HP: " + c.getHitPoints()
                    + " | ATK: " + c.getAttackPower()
            );
            detailLabel.setFont(AppTheme.NORMAL_FONT);
            detailLabel.setForeground(AppTheme.TEXT_WHITE);

            JPanel infoPanel = new JPanel(
                    new GridLayout(3, 1, 0, 5)
            );
            infoPanel.setBackground(
                    AppTheme.colorFor(c.getType())
            );
            infoPanel.setOpaque(true);

            infoPanel.add(nameLabel);
            infoPanel.add(levelLabel);
            infoPanel.add(detailLabel);

            characterCard.add(infoPanel, BorderLayout.CENTER);

            characterCard.setToolTipText(
                    "Detail " + c.getName()
                    + " | HP: " + c.getHitPoints()
                    + " | ATK: " + c.getAttackPower()
            );

            cardsPanel.add(characterCard);
            cardsPanel.add(
                    Box.createRigidArea(new Dimension(0, 10))
            );
        }

        cardsPanel.revalidate();
        cardsPanel.repaint();

        countLabel.setText(
                "Total Karakter: " + manager.getTotalCharacters()
        );

        statusLabel.setText(
                "Rata-rata Level: "
                + String.format(
                        Locale.US,
                        "%.1f",
                        manager.getAverageLevel()
                )
        );
    }
}
