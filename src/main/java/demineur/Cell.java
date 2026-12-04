package demineur;

import java.util.ArrayList;

public class Cell {

    private Pair<Integer, Integer> coordinate;
    private ArrayList<Cell> neighbors;
    private boolean mined;
    private boolean flagged;
    private boolean open;

    public Cell(Pair<Integer, Integer> point) {
        this.coordinate = point;
        this.neighbors = new ArrayList<>();
        this.mined = false;
        this.flagged = false;
        this.open = false;
    }

    public void setMine() {
        this.mined = true;
    }

    public Pair<Integer, Integer> getCoordinate() {
        return this.coordinate;
    }

    public ArrayList<Cell> getNeighbors() {
        return this.neighbors;
    }

    public void linkNeighbour(Cell c) {
        if (!this.neighbors.contains(c)) {
            this.neighbors.add(c);
        }
    }

    public int neighbouringMines() {
        int count = 0;
        for (Cell neighbor : neighbors) {
            if (neighbor.isMined()) {
                count++;
            }
        }
        return count;
    }

    public int open() throws Explode {
        if (this.open || this.flagged) {
            return 0;
        }

        this.open = true;

        if (this.mined) {
            throw new Explode();  // Boom !
        }

        int count = 1;


        if (neighbouringMines() == 0) {
            for (Cell neighbor : neighbors) {
                if (!neighbor.isOpen()) {
                    try {
                        count += neighbor.open();
                    } catch (Explode e) {

                    }
                }
            }
        }

        return count;
    }

    public int toggleFlag() {
        if (this.open) {
            return 0;
        }

        this.flagged = !this.flagged;
        return this.flagged ? 1 : -1;
    }

    public boolean isOpen() {
        return this.open;
    }

    public boolean isFlagged() {
        return this.flagged;
    }

    public boolean isMined() {
        return this.mined;
    }

    public void discover() {
        this.open = true;
    }

    @Override
    public String toString() {
        if (this.flagged) {
            return "F";
        }
        if (!this.open) {
            return "[]";
        }
        if (this.mined) {
            return "X";
        }

        int mines = neighbouringMines();
        if (mines == 0) {
            return "  ";
        }
        return String.valueOf(mines);
    }
}