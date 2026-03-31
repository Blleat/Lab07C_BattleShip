import javax.swing.*;
import java.awt.*;

public class BattleShipFrame extends JFrame {
    private BattleShipBoard board;
    private BattleShipButton[][] buttons = new BattleShipButton[10][10];
    private JLabel missLabel, strikeLabel, totalMissLabel, totalHitLabel;

    private int missCount = 0;
    private int strikeCount = 0;
    private int totalMissCount = 0;
    private int totalHitCount = 0;

    public BattleShipFrame() {
        setTitle("Lab07C_BattleShip");
        setSize(700, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initGame();
        initGUI();
    }

    private void initGame() {
        board = new BattleShipBoard();
        missCount = 0;
        strikeCount = 0;
        totalMissCount = 0;
        totalHitCount = 0;
    }

    private void initGUI() {
        getContentPane().removeAll(); // Clear for resets

        // Title
        JLabel titleLabel = new JLabel("BATTLESHIP", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        add(titleLabel, BorderLayout.NORTH);

        // Grid
        JPanel boardPanel = new JPanel(new GridLayout(10, 10));
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                BattleShipButton btn = new BattleShipButton(r, c);
                btn.setText("~");
                btn.setBackground(new Color(173, 216, 230)); // Light Blue
                btn.setFont(new Font("Arial", Font.BOLD, 20));
                btn.setFocusPainted(false);
                btn.addActionListener(e -> handleFire(btn));
                buttons[r][c] = btn;
                boardPanel.add(btn);
            }
        }
        add(boardPanel, BorderLayout.CENTER);

        // Status & Controls
        JPanel bottomPanel = new JPanel(new GridLayout(2, 1));

        JPanel statusPanel = new JPanel(new GridLayout(1, 4));
        missLabel = new JLabel("Misses: 0/5", SwingConstants.CENTER);
        strikeLabel = new JLabel("Strikes: 0/3", SwingConstants.CENTER);
        totalMissLabel = new JLabel("Total Misses: 0", SwingConstants.CENTER);
        totalHitLabel = new JLabel("Total Hits: 0", SwingConstants.CENTER);

        statusPanel.add(missLabel); statusPanel.add(strikeLabel);
        statusPanel.add(totalMissLabel); statusPanel.add(totalHitLabel);
        bottomPanel.add(statusPanel);

        JPanel controlPanel = new JPanel();
        JButton playAgainBtn = new JButton("Play Again");
        playAgainBtn.addActionListener(e -> promptPlayAgain(true));

        JButton quitBtn = new JButton("Quit");
        quitBtn.addActionListener(e -> promptQuit());

        controlPanel.add(playAgainBtn);
        controlPanel.add(quitBtn);
        bottomPanel.add(controlPanel);

        add(bottomPanel, BorderLayout.SOUTH);
        revalidate();
        repaint();
    }

    private void handleFire(BattleShipButton btn) {
        btn.setEnabled(false); // Disable clicked cell
        int r = btn.getRow();
        int c = btn.getCol();

        if (board.isHit(r, c)) {
            // HIT
            btn.setText("X");
            btn.setBackground(Color.RED);
            totalHitCount++;
            missCount = 0; // Reset consecutive misses

            Ship hitShip = board.getShipAt(r, c);
            hitShip.registerHit();

            if (hitShip.isSunk()) {
                JOptionPane.showMessageDialog(this, "You sunk a ship!");
            }

            if (board.allShipsSunk()) {
                updateStatusDisplay();
                JOptionPane.showMessageDialog(this, "You WIN! All ships are sunk.");
                promptPlayAgain(false);
                return;
            }
        } else {
            // MISS
            btn.setText("M");
            btn.setBackground(Color.YELLOW);
            totalMissCount++;
            missCount++;

            if (missCount >= 5) {
                strikeCount++;
                missCount = 0; // Reset after a strike
                JOptionPane.showMessageDialog(this, "STRIKE " + strikeCount + "!");

                if (strikeCount >= 3) {
                    updateStatusDisplay();
                    JOptionPane.showMessageDialog(this, "You LOSE! 3 Strikes.");
                    promptPlayAgain(false);
                    return;
                }
            }
        }
        updateStatusDisplay();
    }

    private void updateStatusDisplay() {
        missLabel.setText("Misses: " + missCount + "/5");
        strikeLabel.setText("Strikes: " + strikeCount + "/3");
        totalMissLabel.setText("Total Misses: " + totalMissCount);
        totalHitLabel.setText("Total Hits: " + totalHitCount);
    }

    private void promptPlayAgain(boolean isMidGame) {
        String msg = isMidGame ? "Are you sure you want to restart?" : "Do you want to play again?";
        int response = JOptionPane.showConfirmDialog(this, msg, "Play Again?", JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
            initGame();
            initGUI();
        }
    }

    private void promptQuit() {
        int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to quit?", "Quit Game", JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}