// File Name: SmartHomeDashboardApplet.java
// Demonstrates Applet Event Handling using ActionListener

import java.applet.Applet;
import java.awt.Button;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
<applet code="SmartHomeDashboardApplet.class" width="400" height="300">
</applet>
*/

public class SmartHomeDashboardApplet extends Applet implements ActionListener {

    Button onButton;
    Button offButton;

    // Called once when the applet is initialized
    public void init() {

        // Create buttons
        onButton = new Button("ON");
        offButton = new Button("OFF");

        // Add buttons to applet
        add(onButton);
        add(offButton);

        // Register action listeners
        onButton.addActionListener(this);
        offButton.addActionListener(this);

        // Default background
        setBackground(Color.BLACK);
    }

    // Handles button click events
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == onButton) {
            setBackground(Color.YELLOW);
            repaint();
        } 
        else if (e.getSource() == offButton) {
            setBackground(Color.BLACK);
            repaint();
        }
    }

    // Display text on applet
    public void paint(Graphics g) {
        g.setColor(Color.WHITE);
        g.drawString("Smart Home Virtual Light Controller", 80, 200);
        g.drawString("Click ON or OFF to control the light", 90, 220);
    }
}
