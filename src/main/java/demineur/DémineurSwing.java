package demineur;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class DémineurSwing extends JFrame {

    private Game game;
    private Grid grid;
    private JButton[][] buttons;

    public DémineurSwing() {
        this.game = new Game();      // ton Game existant
        this.grid = new Grid(game);

        int w = game.getWidth();
        int h = game.getHeight();

        this.buttons = new JButton[w][h];

        setTitle("Démineur");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(h, w));

        // Création des boutons
        for (int y = h - 1; y >= 0; y--) {
            for (int x = 0; x < w; x++) {
                JButton btn = new JButton("■");
                btn.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));

                int fx = x;
                int fy = y;

                btn.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        Cell cell = grid.get(new Pair<>(fx, fy));

                        try {
                            if (SwingUtilities.isLeftMouseButton(e)) {
                                cell.open();
                            } else if (SwingUtilities.isRightMouseButton(e)) {
                                cell.toggleFlag();
                            }
                        } catch (Explode ex) {
                            revealAll();
                            JOptionPane.showMessageDialog(null, "💥 Perdu !");
                        }

                        refresh();
                    }
                });

                buttons[x][y] = btn;
                add(btn);
            }
        }

        pack();
        setVisible(true);
    }

    private void refresh() {
        int w = game.getWidth();
        int h = game.getHeight();

        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                buttons[x][y].setText(grid.get(new Pair<>(x, y)).toString());
            }
        }
    }

    private void revealAll() {
        int w = game.getWidth();
        int h = game.getHeight();

        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                grid.get(new Pair<>(x, y)).discover();
            }
        }
        refresh();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DémineurSwing::new);
    }
}
