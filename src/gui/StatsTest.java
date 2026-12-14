package gui;
import javax.swing.*;
import java.awt.*;

public class StatsTest extends JFrame {
    public StatsTest(String title){
        setSize(400, 300);
        setTitle(title);
        Container cp = getContentPane();
        cp.add(new StatsPanel(100, 60, 40, 7, 3));
    }
    public static void main(String[] args) {
      StatsTest win = new StatsTest("Village statistics");
      win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      win.setVisible(true);
    }

}
