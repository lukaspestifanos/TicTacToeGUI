import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToeFrame extends JFrame
{
    private static final int ROW = 3;
    private static final int COL = 3;
    private TicTacToeTile[][] board = new TicTacToeTile[ROW][COL];
    private String player = "X";
    private int moveCnt = 0;
    private static final int MOVES_FOR_WIN = 5;
    private static final int MOVES_FOR_TIE = 7;

    public TicTacToeFrame()
    {
        super("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(ROW, COL));

        ActionListener tileListener = new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                TicTacToeTile tile = (TicTacToeTile) e.getSource();
                int row = tile.getRow();
                int col = tile.getCol();

                if (!isValidMove(row, col))
                {
                    JOptionPane.showMessageDialog(TicTacToeFrame.this,
                            "That square is already taken. Pick another.",
                            "Invalid Move", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                tile.setText(player);
                tile.setFont(new Font("Arial", Font.BOLD, 48));
                moveCnt++;

                if (moveCnt >= MOVES_FOR_WIN)
                {
                    if (isWin(player))
                    {
                        JOptionPane.showMessageDialog(TicTacToeFrame.this,
                                "Player " + player + " wins!",
                                "Winner!", JOptionPane.INFORMATION_MESSAGE);
                        promptPlayAgain();
                        return;
                    }
                }

                if (moveCnt >= MOVES_FOR_TIE)
                {
                    if (isTie())
                    {
                        JOptionPane.showMessageDialog(TicTacToeFrame.this,
                                "It's a tie! No winner this round.",
                                "Tie Game", JOptionPane.INFORMATION_MESSAGE);
                        promptPlayAgain();
                        return;
                    }
                }

                if (moveCnt == ROW * COL)
                {
                    JOptionPane.showMessageDialog(TicTacToeFrame.this,
                            "Board is full. It's a tie!",
                            "Tie Game", JOptionPane.INFORMATION_MESSAGE);
                    promptPlayAgain();
                    return;
                }

                if (player.equals("X"))
                {
                    player = "O";
                }
                else
                {
                    player = "X";
                }
            }
        };

        for (int row = 0; row < ROW; row++)
        {
            for (int col = 0; col < COL; col++)
            {
                board[row][col] = new TicTacToeTile(row, col);
                board[row][col].setText(" ");
                board[row][col].setFont(new Font("Arial", Font.BOLD, 48));
                board[row][col].setPreferredSize(new Dimension(100, 100));
                board[row][col].addActionListener(tileListener);
                boardPanel.add(board[row][col]);
            }
        }

        JButton quitButton = new JButton("Quit");
        quitButton.setFont(new Font("Arial", Font.PLAIN, 20));
        quitButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                int result = JOptionPane.showConfirmDialog(TicTacToeFrame.this,
                        "Are you sure you want to quit?",
                        "Quit", JOptionPane.YES_NO_OPTION);
                if (result == JOptionPane.YES_OPTION)
                {
                    System.exit(0);
                }
            }
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(quitButton);

        add(boardPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void promptPlayAgain()
    {
        int result = JOptionPane.showConfirmDialog(this,
                "Would you like to play again?",
                "Play Again?", JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION)
        {
            clearBoard();
        }
        else
        {
            System.exit(0);
        }
    }

    private void clearBoard()
    {
        for (int row = 0; row < ROW; row++)
        {
            for (int col = 0; col < COL; col++)
            {
                board[row][col].setText(" ");
            }
        }
        player = "X";
        moveCnt = 0;
    }

    private boolean isValidMove(int row, int col)
    {
        return board[row][col].getText().equals(" ");
    }

    private boolean isWin(String player)
    {
        return isColWin(player) || isRowWin(player) || isDiagonalWin(player);
    }

    private boolean isColWin(String player)
    {
        for (int col = 0; col < COL; col++)
        {
            if (board[0][col].getText().equals(player) &&
                    board[1][col].getText().equals(player) &&
                    board[2][col].getText().equals(player))
            {
                return true;
            }
        }
        return false;
    }

    private boolean isRowWin(String player)
    {
        for (int row = 0; row < ROW; row++)
        {
            if (board[row][0].getText().equals(player) &&
                    board[row][1].getText().equals(player) &&
                    board[row][2].getText().equals(player))
            {
                return true;
            }
        }
        return false;
    }

    private boolean isDiagonalWin(String player)
    {
        if (board[0][0].getText().equals(player) &&
                board[1][1].getText().equals(player) &&
                board[2][2].getText().equals(player))
        {
            return true;
        }
        if (board[0][2].getText().equals(player) &&
                board[1][1].getText().equals(player) &&
                board[2][0].getText().equals(player))
        {
            return true;
        }
        return false;
    }

    private boolean isTie()
    {
        boolean xFlag = false;
        boolean oFlag = false;

        for (int row = 0; row < ROW; row++)
        {
            if (board[row][0].getText().equals("X") ||
                    board[row][1].getText().equals("X") ||
                    board[row][2].getText().equals("X"))
            {
                xFlag = true;
            }
            if (board[row][0].getText().equals("O") ||
                    board[row][1].getText().equals("O") ||
                    board[row][2].getText().equals("O"))
            {
                oFlag = true;
            }
            if (!(xFlag && oFlag))
            {
                return false;
            }
            xFlag = oFlag = false;
        }

        for (int col = 0; col < COL; col++)
        {
            if (board[0][col].getText().equals("X") ||
                    board[1][col].getText().equals("X") ||
                    board[2][col].getText().equals("X"))
            {
                xFlag = true;
            }
            if (board[0][col].getText().equals("O") ||
                    board[1][col].getText().equals("O") ||
                    board[2][col].getText().equals("O"))
            {
                oFlag = true;
            }
            if (!(xFlag && oFlag))
            {
                return false;
            }
            xFlag = oFlag = false;
        }

        if (board[0][0].getText().equals("X") ||
                board[1][1].getText().equals("X") ||
                board[2][2].getText().equals("X"))
        {
            xFlag = true;
        }
        if (board[0][0].getText().equals("O") ||
                board[1][1].getText().equals("O") ||
                board[2][2].getText().equals("O"))
        {
            oFlag = true;
        }
        if (!(xFlag && oFlag))
        {
            return false;
        }
        xFlag = oFlag = false;

        if (board[0][2].getText().equals("X") ||
                board[1][1].getText().equals("X") ||
                board[2][0].getText().equals("X"))
        {
            xFlag = true;
        }
        if (board[0][2].getText().equals("O") ||
                board[1][1].getText().equals("O") ||
                board[2][0].getText().equals("O"))
        {
            oFlag = true;
        }
        if (!(xFlag && oFlag))
        {
            return false;
        }

        return true;
    }
}