// File Name: ArchitectureBlueprintVisualizer.java
// Program to demonstrate drawing shapes using Java Applet Graphics

import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

/*
<applet code="ArchitectureBlueprintVisualizer.class" width="600" height="400">
</applet>
*/

public class ArchitectureBlueprintVisualizer extends Applet {

    // This method is automatically called when the applet runs
    public void paint(Graphics g) {

        // Set background color (conceptual blueprint style)
        setBackground(Color.WHITE);

        // ----------- DRAW ROOM (Rectangle) -----------
        g.setColor(Color.BLACK);
        g.drawRect(50, 50, 300, 200);
        g.drawString("Room", 180, 45);

        // ----------- DRAW WALLS (Lines) -----------
        g.setColor(Color.BLUE);

        // Vertical walls
        g.drawLine(50, 50, 50, 250);
        g.drawLine(350, 50, 350, 250);

        // Horizontal walls
        g.drawLine(50, 50, 350, 50);
        g.drawLine(50, 250, 350, 250);

        // Inner wall
        g.drawLine(200, 50, 200, 250);
        g.drawString("Wall", 205, 150);

        // ----------- DRAW PILLAR (Small Rectangle) -----------
        g.setColor(Color.DARK_GRAY);
        g.drawRect(90, 90, 30, 30);
        g.drawString("Pillar", 80, 135);

        // ----------- DRAW VENT (Circle) -----------
        g.setColor(Color.RED);
        g.drawOval(260, 120, 50, 50);
        g.drawString("Vent", 270, 185);

        // ----------- TITLE -----------
        g.setColor(Color.BLACK);
        g.drawString("Architecture Blueprint Visualizer", 170, 320);
    }
}
