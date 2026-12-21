import java.awt.*;
import java.awt.event.*;
import javax.swing.*; 
public class TicTacToe extends JFrame implements ActionListener {
    JButton[] buttons = new JButton[9];
    char player = 'X';
    TicTacToe() {
        setTitle("Tic Tac Toe");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 3));
        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton();
            buttons[i].setFont(new Font("Arial", Font.BOLD, 50));
            buttons[i].addActionListener(this);
            add(buttons[i]);
        }
        setVisible(true);
        setLocationRelativeTo(null);
    }
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();
        if (!button.getText().equals("")) {
            return;
        }
        button.setText("" + player);
        if (checkWinner()) {
            JOptionPane.showMessageDialog(
                this,
                "Player " + player + " Wins!",
                "Game Over",
                JOptionPane.INFORMATION_MESSAGE
            );
            resetGame();
        }
        else if (checkDraw()) {
            JOptionPane.showMessageDialog(
                this,
                "Game Draw!",
                "Game Over",
                JOptionPane.INFORMATION_MESSAGE
            );
            resetGame();
        }
        else {
            if (player == 'X') {
                player = 'O';
            }
            else {
                player = 'X';
            }
        }
    }
    public boolean checkWinner() {
        int[][] win = {
            {0,1,2},
            {3,4,5},
            {6,7,8},
            {0,3,6},
            {1,4,7},
            {2,5,8},
            {0,4,8},
            {2,4,6}
        };
        for (int i = 0; i < 8; i++) {
            int a = win[i][0];
            int b = win[i][1];
            int c = win[i][2];
            if (!buttons[a].getText().equals("") &&
                buttons[a].getText().equals(buttons[b].getText()) &&
                buttons[b].getText().equals(buttons[c].getText())) {
                return true;
            }
        }
        return false;
    }
    public boolean checkDraw() {
        for (int i = 0; i < 9; i++) {
            if (buttons[i].getText().equals("")) {
                return false;
            }
        }
        return true;
    }
    public void resetGame() {
        for (int i = 0; i < 9; i++) {
            buttons[i].setText("");
        }
        player = 'X';
    }
    public static void main(String[] args) {
        new TicTacToe();
    }
}
