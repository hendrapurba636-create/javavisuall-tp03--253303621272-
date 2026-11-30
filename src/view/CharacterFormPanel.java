
package view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class CharacterFormPanel extends JPanel {

    private CharacterManager manager;
    private Runnable onAdded;

    private JTextField nameField;
    private JComboBox<CharacterType> roleBox;
    private JSpinner levelSpinner;
    private JLabel messageLabel;

    private Border originalNameBorder;
    private Border originalRoleBorder;
    private Border originalLevelBorder;

    public CharacterFormPanel(CharacterManager manager, Runnable onAdded) {
        this.manager = manager;
        this.onAdded = onAdded;

        setLayout(new GridLayout(0, 1, 5, 5));
        setBorder(BorderFactory.createTitledBorder("Tambah Karakter"));

        nameField = new JTextField(15);
        roleBox = new JComboBox<>(CharacterType.values());
        levelSpinner = new JSpinner(
            new SpinnerNumberModel(1, 1, 99, 1)
        );

        originalNameBorder = nameField.getBorder();
        originalRoleBorder = roleBox.getBorder();
        originalLevelBorder = levelSpinner.getBorder();

        messageLabel = new JLabel(" ");

        JButton saveButton = new JButton("Tambah Karakter");
        saveButton.addActionListener(e -> onSave());

        add(new JLabel("Nama Karakter:"));
        add(nameField);

        add(new JLabel("Role:"));
        add(roleBox);

        add(new JLabel("Level:"));
        add(levelSpinner);

        add(saveButton);
        add(messageLabel);
    }

    private String validateName(String name) {

        if (name.isEmpty()) {
            return "Nama wajib diisi";
        }

        if (name.length() < 3 || name.length() > 20) {
            return "Nama harus 3-20 karakter";
        }

        if (!name.matches("[A-Za-z ]+")) {
            return "Nama hanya boleh huruf dan spasi";
        }

        if (name.contains("  ")) {
            return "Nama tidak boleh menggunakan spasi ganda";
        }

        if (manager.isNameTaken(name)) {
            return "Nama sudah digunakan";
        }

        return null;
    }

    private void onSave() {

        clearMessage();

        String name = nameField.getText().trim();

        String errorMessage = validateName(name);

        if (errorMessage != null) {
            showError(errorMessage, nameField);
            nameField.requestFocus();
            return;
        }

        try {
            levelSpinner.commitEdit();

            CharacterType role =
                (CharacterType) roleBox.getSelectedItem();

            int level = (Integer) levelSpinner.getValue();

            Character newCharacter =
                new Character(name, role, level);

            manager.addCharacter(newCharacter);

            messageLabel.setForeground(new Color(0, 150, 0));
            messageLabel.setText("Karakter berhasil ditambahkan!");

            nameField.setText("");
            roleBox.setSelectedIndex(0);
            levelSpinner.setValue(1);

            if (onAdded != null) {
                onAdded.run();
            }

        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage(), levelSpinner);

        } catch (java.text.ParseException ex) {
            showError("Level harus berupa angka yang valid", levelSpinner);
        }
    }

    private void showError(String message, JComponent source) {

        messageLabel.setForeground(Color.RED);
        messageLabel.setText(message);

        source.setBorder(
            BorderFactory.createLineBorder(Color.RED, 2)
        );

        source.requestFocus();
    }

    private void clearMessage() {

        messageLabel.setText(" ");

        nameField.setBorder(originalNameBorder);
        roleBox.setBorder(originalRoleBorder);
        levelSpinner.setBorder(originalLevelBorder);
    }
}
