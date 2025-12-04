package Main;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class MainMenu extends JFrame {
    BufferedImage background;
    GameArea gameArea;

    JButton playButton;
    JButton exitButton;
    JButton settingsButton;
    JButton saves;

    public MainMenu(GameArea gameArea) {
        this.gameArea = gameArea;
        try {
            background = ImageIO.read(getClass().getResource("/Res/Main_Menu/Main Menu.png"));
        }
        catch (Exception e){
            e.printStackTrace();
        }

        playButton = new JButton("");
        exitButton = new JButton("");
        settingsButton = new JButton("");
        saves = new JButton("");

        playButton.setOpaque(false);
        exitButton.setOpaque(false);
        settingsButton.setOpaque(false);
        saves.setOpaque(false);

        playButton.setContentAreaFilled(false);
        exitButton.setContentAreaFilled(false);
        settingsButton.setContentAreaFilled(false);
        saves.setContentAreaFilled(false);

        playButton.setBorderPainted(false);
        exitButton.setBorderPainted(false);
        settingsButton.setBorderPainted(false);
        saves.setBorderPainted(false);

        playButton.setBounds(125, 140, 335, 80);
        saves.setBounds(125, 265, 335, 80);
        settingsButton.setBounds(125, 390, 335, 80);
        exitButton.setBounds(125, 515, 335, 80);

        playButton.addActionListener(e -> {
            gameArea.main = false;
            gameArea.requestFocusInWindow();
        });

        settingsButton.addActionListener(e -> {
            new Settings_Menu(gameArea);
        });

        saves.addActionListener(e -> {
            int[] data = GameState.loadGame();
            if (data != null) {
                gameArea.room.setRoomById(data[2], gameArea.player);
                gameArea.player.setPosition(new int[]{data[0], data[1]});
                gameArea.main = false;
                gameArea.requestFocusInWindow();
            }
        });

        exitButton.addActionListener(e -> {
            System.exit(0);
        });

        gameArea.add(playButton);
        gameArea.add(exitButton);
        gameArea.add(settingsButton);
        gameArea.add(saves);

        updateButtonStates();
    }

    public void updateButtonStates() {
        boolean mainActive = gameArea.main;
        playButton.setEnabled(mainActive);
        exitButton.setEnabled(mainActive);
        settingsButton.setEnabled(mainActive);
        saves.setEnabled(mainActive);
    }



    public void draw(Graphics2D g2) {
        g2.drawImage(background, 0, 0, 1475, 730,  null);
    }
}
