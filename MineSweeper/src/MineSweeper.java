import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class MineSweeper {

  private class MineTile extends JButton {
    int r, c;

    public MineTile(int r, int c) {
      this.r = r;
      this.c = c;
    }
  }

  int tileSize = 70;
  int numRows = 8;
  int numCols = numRows;
  int boardWidth = tileSize * numCols;
  int boardHeight = numRows * tileSize;

  JFrame frame = new JFrame("Minesweeper");
  JLabel textLabel = new JLabel();
  JPanel textPanel = new JPanel();
  JPanel boardPanel = new JPanel();

  int mineCount = 63;
  MineTile[][] board = new MineTile[numRows][numCols];
  ArrayList<MineTile> mineList;
  Random random = new Random();

  int tilesClicked = 0;
  boolean gameOver = false;

  JButton hintButton;
  JButton restartButton;

  public MineSweeper() {
    frame.setSize(boardWidth, boardHeight + 70);
    frame.setLocationRelativeTo(null);
    frame.setResizable(false);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setLayout(new BorderLayout());

    textLabel.setFont(new Font("Arial", Font.BOLD, 20));
    textLabel.setHorizontalAlignment(JLabel.CENTER);
    textLabel.setText("Minesweeper: " + mineCount);
    textLabel.setOpaque(true);

    hintButton = new JButton("Sicheres Feld markieren");
    hintButton.addActionListener(e -> {
      if (gameOver) return;
      MineTile safe = findSafeTile();
      resetTileColors();
      if (safe != null) {
        safe.setBackground(Color.CYAN);
      } else {
        textLabel.setText("Kein sicherer Zug gefunden");
      }
    });

    restartButton = new JButton("Neustarten");
    restartButton.addActionListener(e -> restartGame());


    JPanel buttonPanel = new JPanel();
    buttonPanel.add(hintButton);
    buttonPanel.add(restartButton);

    textPanel.setLayout(new BorderLayout());
    textPanel.add(textLabel, BorderLayout.CENTER);
    textPanel.add(buttonPanel, BorderLayout.EAST);
    frame.add(textPanel, BorderLayout.NORTH);


    boardPanel.setLayout(new GridLayout(numRows, numCols));
    frame.add(boardPanel);

    initializeBoard();
    frame.setVisible(true);
    setMines();


    frame.addKeyListener(new KeyAdapter() {
      @Override
      public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_F9) {
          boolean visible = hintButton.isVisible();
          hintButton.setVisible(!visible);
          restartButton.setVisible(!visible);
        }
      }
    });
    frame.setFocusable(true);
    frame.requestFocusInWindow();
  }

  void initializeBoard() {
    boardPanel.removeAll();
    for (int r = 0; r < numRows; r++) {
      for (int c = 0; c < numCols; c++) {
        MineTile tile = new MineTile(r, c);
        board[r][c] = tile;

        tile.setFocusable(false);
        tile.setMargin(new Insets(0, 0, 0, 0));
        tile.setFont(new Font("Arial Unicode Ms", Font.PLAIN, 40));
        tile.setBackground(null);

        tile.addMouseListener(new MouseAdapter() {
          @Override
          public void mousePressed(MouseEvent e) {
            if (gameOver) return;

            MineTile tile = (MineTile) e.getSource();

            if (e.getButton() == MouseEvent.BUTTON1) {
              if (tile.getText().equals("")) {
                if (mineList.contains(tile)) {
                  revealMines();
                } else {
                  checkMine(tile.r, tile.c);
                }
              }
            } else if (e.getButton() == MouseEvent.BUTTON3) {
              if (tile.getText().equals("") && tile.isEnabled()) {
                tile.setText("🚩");
              } else if (tile.getText().equals("🚩")) {
                tile.setText("");
              }
            }
          }
        });

        boardPanel.add(tile);
      }
    }
    boardPanel.revalidate();
    boardPanel.repaint();
  }

  void setMines() {
    mineList = new ArrayList<>();
    int mineLeft = mineCount;

    while (mineLeft > 0) {
      int r = random.nextInt(numRows);
      int c = random.nextInt(numCols);
      MineTile tile = board[r][c];

      if (!mineList.contains(tile)) {
        mineList.add(tile);
        mineLeft--;
      }
    }
  }

  void revealMines() {
    for (MineTile tile : mineList) {
      tile.setText("💣");
      tile.setBackground(Color.RED);
    }
    gameOver = true;
    textLabel.setText("Game Over");
  }

  void checkMine(int r, int c) {
    if (r < 0 || r >= numRows || c < 0 || c >= numCols) return;

    MineTile tile = board[r][c];
    if (!tile.isEnabled()) return;

    tile.setEnabled(false);
    tilesClicked++;

    int minesFound = 0;
    for (int dr = -1; dr <= 1; dr++) {
      for (int dc = -1; dc <= 1; dc++) {
        if (dr == 0 && dc == 0) continue;
        minesFound += countMine(r + dr, c + dc);
      }
    }

    if (minesFound > 0) {
      tile.setText(String.valueOf(minesFound));
    } else {
      tile.setText("");
      for (int dr = -1; dr <= 1; dr++) {
        for (int dc = -1; dc <= 1; dc++) {
          if (dr == 0 && dc == 0) continue;
          checkMine(r + dr, c + dc);
        }
      }
    }

    if (tilesClicked == numCols * numRows - mineList.size()) {
      gameOver = true;
      textLabel.setText("Mines Cleared!");
    }
  }

  int countMine(int r, int c) {
    if (r < 0 || r >= numRows || c < 0 || c >= numCols) return 0;
    return mineList.contains(board[r][c]) ? 1 : 0;
  }


  MineTile findSafeTile() {
    for (int r = 0; r < numRows; r++) {
      for (int c = 0; c < numCols; c++) {
        MineTile tile = board[r][c];

        if (tile.isEnabled()) continue;
        if (tile.getText().equals("") || tile.getText().equals("🚩")) continue;

        int number;
        try {
          number = Integer.parseInt(tile.getText());
        } catch (Exception e) {
          continue;
        }

        ArrayList<MineTile> hidden = new ArrayList<>();
        int flags = 0;

        for (int dr = -1; dr <= 1; dr++) {
          for (int dc = -1; dc <= 1; dc++) {
            if (dr == 0 && dc == 0) continue;
            int nr = r + dr;
            int nc = c + dc;

            if (nr < 0 || nr >= numRows || nc < 0 || nc >= numCols) continue;

            MineTile neighbor = board[nr][nc];

            if (neighbor.getText().equals("🚩")) {
              flags++;
            } else if (neighbor.isEnabled() && neighbor.getText().equals("")) {
              hidden.add(neighbor);
            }
          }
        }

        if (flags == number && !hidden.isEmpty()) {
          return hidden.get(0);
        }
      }
    }
    return null;
  }

  void resetTileColors() {
    for (int r = 0; r < numRows; r++) {
      for (int c = 0; c < numCols; c++) {
        board[r][c].setBackground(null);
      }
    }
  }

  void restartGame() {
    tilesClicked = 0;
    gameOver = false;
    textLabel.setText("Minesweeper: " + mineCount);
    initializeBoard();
    setMines();
  }

  public static void main(String[] args) {
    new MineSweeper();
  }
}
