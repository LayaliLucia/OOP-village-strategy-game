package gui;
import javax.swing.*;
import java.awt.*;

public class StatsPanel extends JPanel {
    private int gold;
    private int wood;
    private int iron;
    private int victories;
    private int defeats;

    public StatsPanel(int gold, int wood, int iron, int victories, int defeats) {
        this.gold = gold;
        this.wood = wood;
        this.iron = iron;
        this.victories = victories;
        this.defeats = defeats;
    }

    public void paintComponent(Graphics g) {
          super.paintComponent(g);

          g.setColor(Color.yellow);
          g.fillRect(50, 200 - gold / 5, 40, gold / 5);
          g.drawString("Gold", 50, 215);

          g.setColor(Color.green);
          g.fillRect(110, 200 - wood / 5, 40, wood / 5);
          g.drawString("Wood", 110, 215);

          g.setColor(Color.gray);
          g.fillRect(170, 200 - iron / 5, 40, iron / 5);
          g.drawString("Iron", 170, 215);

          g.setColor(Color.BLUE);
          g.fillRect(250, 200 - victories * 10, 40, victories * 10);
          g.drawString("Wins",250, 215);

          g.setColor(Color.RED);
          g.fillRect(310, 200 - defeats * 10, 40, defeats * 10);
          g.drawString("Losses",310, 215);

          g.setColor(Color.BLACK);
          g.drawLine(40, 200, 360, 200);
        }
    }
