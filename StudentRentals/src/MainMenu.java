import javax.swing.*;
import javax.swing.event.*;

import java.awt.*;
import java.awt.event.*;

public class MainMenu extends JMenuBar {

    public JMenu menuFile = new JMenu("File");

    public MainMenu() {
        add(menuFile);
        menuFile.addSeparator();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        MainMenu app = new MainMenu();
        frame.getContentPane().add(app, BorderLayout.CENTER);
        frame.setSize(660, 450);
        frame.setVisible(true);
        frame.addWindowListener(
                new WindowAdapter() {
                    public void windowClosing(WindowEvent e) {
                        System.exit(0);
                    }
                });
    }
}
