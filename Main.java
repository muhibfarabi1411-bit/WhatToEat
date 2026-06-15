package WhatToEat;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> { // ni GUI code
            new MainFrame().setVisible(true);
        });

    }
}