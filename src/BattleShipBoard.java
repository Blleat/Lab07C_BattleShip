import java.util.ArrayList;
import java.util.Random;

public class BattleShipBoard {
    private Ship[][] grid = new Ship[10][10];
    private ArrayList<Ship> ships = new ArrayList<>();
    private Random rand = new Random();

    public BattleShipBoard() {
        placeShipsRandomly();
    }

    private void placeShipsRandomly() {
        int[] shipSizes = {5, 4, 3, 3, 2};
        for (int size : shipSizes) {
            Ship ship = new Ship(size);
            ships.add(ship);
            boolean placed = false;

            while (!placed) {
                boolean horizontal = rand.nextBoolean();
                int row = rand.nextInt(10);
                int col = rand.nextInt(10);

                if (canPlaceShip(row, col, size, horizontal)) {
                    placeShip(ship, row, col, size, horizontal);
                    placed = true;
                }
            }
        }
    }

    private boolean canPlaceShip(int row, int col, int size, boolean horizontal) {
        if (horizontal) {
            if (col + size > 10) return false;
            for (int c = col; c < col + size; c++) {
                if (grid[row][c] != null) return false;
            }
        } else {
            if (row + size > 10) return false;
            for (int r = row; r < row + size; r++) {
                if (grid[r][col] != null) return false;
            }
        }
        return true;
    }

    private void placeShip(Ship ship, int row, int col, int size, boolean horizontal) {
        if (horizontal) {
            for (int c = col; c < col + size; c++) grid[row][c] = ship;
        } else {
            for (int r = row; r < row + size; r++) grid[r][col] = ship;
        }
    }

    public boolean isHit(int row, int col) {
        return grid[row][col] != null;
    }

    public Ship getShipAt(int row, int col) {
        return grid[row][col];
    }

    public boolean allShipsSunk() {
        for (Ship s : ships) {
            if (!s.isSunk()) return false;
        }
        return true;
    }
}