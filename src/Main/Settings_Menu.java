package Main;

import Items.Key;

import javax.swing.*;
import java.util.Set;

public class Settings_Menu extends JFrame {
    GameArea gameArea;

    JSlider volumeSlider;
    JCheckBox showHitboxes;
    JSlider playerSpeed;

    JComboBox<String> keybindUp;
    JComboBox<String> keybindDown;
    JComboBox<String> keybindLeft;
    JComboBox<String> keybindRight;

    JComboBox<String> keybindPickup;
    JComboBox<String> keybindDrop;
    JComboBox<String> keybindInteract;

    public Settings_Menu(GameArea gameArea) {
        super("Settings");

        this.gameArea = gameArea;
        setSize(500, 650);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        JLabel volumeLabel = new JLabel("Volume");
        volumeLabel.setBounds(40, 20, 200, 30);
        add(volumeLabel);

        volumeSlider = new JSlider(0, 100, Settings.getVolume());
        volumeSlider.setBounds(40, 50, 400, 50);
        add(volumeSlider);

        showHitboxes = new JCheckBox("Show Hitboxes", Settings.getShowHitBoxes());
        showHitboxes.setBounds(40, 120, 200, 30);
        add(showHitboxes);

        JLabel speedLabel = new JLabel("Player Speed");
        speedLabel.setBounds(40, 170, 200, 30);
        add(speedLabel);

        playerSpeed = new JSlider(1, 10, Settings.getSpeed());
        playerSpeed.setBounds(40, 200, 400, 50);
        add(playerSpeed);

        JLabel keybindLabel = new JLabel("Keybinds");
        keybindLabel.setBounds(40, 260, 200, 30);
        add(keybindLabel);

        String[] keys = {
                "W", "A", "S", "D",
                "Arrow Up", "Arrow Down", "Arrow Left", "Arrow Right",
                "Space", "Shift", "Ctrl", "Alt", "E", "Q", "F", "R", "X", "C"
        };

        JLabel upLabel = new JLabel("Move Up:");
        upLabel.setBounds(40, 300, 120, 30);
        add(upLabel);

        keybindUp = new JComboBox<>(keys);
        keybindUp.setBounds(160, 300, 150, 30);
        keybindUp.setSelectedItem(Settings.getKeybind("moveUp"));
        add(keybindUp);

        JLabel downLabel = new JLabel("Move Down:");
        downLabel.setBounds(40, 340, 120, 30);
        add(downLabel);

        keybindDown = new JComboBox<>(keys);
        keybindDown.setBounds(160, 340, 150, 30);
        keybindDown.setSelectedItem(Settings.getKeybind("moveDown"));
        add(keybindDown);

        JLabel leftLabel = new JLabel("Move Left:");
        leftLabel.setBounds(40, 380, 120, 30);
        add(leftLabel);

        keybindLeft = new JComboBox<>(keys);
        keybindLeft.setBounds(160, 380, 150, 30);
        keybindLeft.setSelectedItem(Settings.getKeybind("moveLeft"));
        add(keybindLeft);

        JLabel rightLabel = new JLabel("Move Right:");
        rightLabel.setBounds(40, 420, 120, 30);
        add(rightLabel);

        keybindRight = new JComboBox<>(keys);
        keybindRight.setBounds(160, 420, 150, 30);
        keybindRight.setSelectedItem(Settings.getKeybind("moveRight"));
        add(keybindRight);

        JLabel pickupLabel = new JLabel("Pick Up:");
        pickupLabel.setBounds(40, 460, 120, 30);
        add(pickupLabel);

        keybindPickup = new JComboBox<>(keys);
        keybindPickup.setBounds(160, 460, 150, 30);
        keybindPickup.setSelectedItem(Settings.getKeybind("pickup"));
        add(keybindPickup);

        JLabel dropLabel = new JLabel("Drop:");
        dropLabel.setBounds(40, 500, 120, 30);
        add(dropLabel);

        keybindDrop = new JComboBox<>(keys);
        keybindDrop.setBounds(160, 500, 150, 30);
        keybindDrop.setSelectedItem(Settings.getKeybind("drop"));
        add(keybindDrop);

        JLabel interactLabel = new JLabel("Interact:");
        interactLabel.setBounds(40, 540, 120, 30);
        add(interactLabel);

        keybindInteract = new JComboBox<>(keys);
        keybindInteract.setBounds(160, 540, 150, 30);
        keybindInteract.setSelectedItem(Settings.getKeybind("interact"));
        add(keybindInteract);


        JButton save = new JButton("Save");
        save.setBounds(250, 560, 100, 30);
        save.addActionListener(e -> saveSettings());
        add(save);

        JButton close = new JButton("Close");
        close.setBounds(360, 560, 100, 30);
        close.addActionListener(e -> this.setVisible(false));
        add(close);

        setVisible(true);
    }


    private void saveSettings() {
        Settings.setVolume(volumeSlider.getValue());
        Settings.setShowHitBoxes(showHitboxes.isSelected());
        Settings.setSpeed(playerSpeed.getValue());

        Settings.setKeybind("moveUp", (String) keybindUp.getSelectedItem());
        Settings.setKeybind("moveDown", (String) keybindDown.getSelectedItem());
        Settings.setKeybind("moveLeft", (String) keybindLeft.getSelectedItem());
        Settings.setKeybind("moveRight", (String) keybindRight.getSelectedItem());
        Settings.setKeybind("pickup", (String) keybindPickup.getSelectedItem());
        Settings.setKeybind("drop", (String) keybindDrop.getSelectedItem());
        Settings.setKeybind("interact", (String) keybindInteract.getSelectedItem());

        gameArea.keyHandler.loadKeysFromSettings();

        System.out.println("Settings saved!");
        Settings.printSettings();

        this.setVisible(false);
    }
}
