package com.example.models;

import com.example.constants.CellMarker;
import com.example.exceptions.InvalidCellException;
import com.example.exceptions.InvalidMoveException;

public class GameBoard {
    private final GameCell[][] cells;

    public GameBoard(int boardSize) {
        cells = new GameCell[boardSize][boardSize];
        for (int i = 0; i < boardSize; ++i) {
            for (int j = 0; j < boardSize; ++j) {
                cells[i][j] = new GameCell(i, j);
            }
        }
    }

    private GameBoard(GameCell[][] otherCells) {
        this.cells = new GameCell[otherCells.length][otherCells.length];
        for (int i = 0; i < otherCells.length; ++i) {
            for (int j = 0; j < otherCells.length; ++j) {
                this.cells[i][j] = new GameCell(otherCells[i][j]);
            }
        }
    }

    public void setCell(Cell cell, CellMarker marker) throws InvalidMoveException {
        if (isInvalidCell(cell))
            throw new InvalidMoveException("cell out of bounds");
        int row = cell.getRow();
        int col = cell.getCol();

        GameCell targetCell = cells[row][col];

        if (targetCell.isOccupied())
            throw new InvalidMoveException("cell already occupied");
        targetCell.setMarker(marker);
    }

    private boolean isInvalidCell(Cell cell) {
        int row = cell.getRow();
        int col = cell.getCol();
        return row < 0 || row >= cells.length || col < 0 || col >= cells.length;
    }

    public void reset(Cell cell) throws InvalidMoveException {
        if (isInvalidCell(cell))
            throw new InvalidMoveException("cell out of bounds");
        int row = cell.getRow();
        int col = cell.getCol();

        GameCell targetCell = cells[row][col];
        targetCell.reset();
    }

    public GameBoard createCopy() {
        return new GameBoard(this.cells);
    }

    // TODO: can optimize
    public boolean allCellsSet() {
        for (GameCell[] row : cells) {
            for (GameCell cell : row) {
                if (!cell.isOccupied())
                    return false;
            }
        }
        return true;
    }

    public int getSize() {
        return cells.length;
    }

    public CellMarker getMarker(Cell cell) throws InvalidCellException {
        if (isInvalidCell(cell))
            throw new InvalidCellException("cell out of bounds");
        int row = cell.getRow();
        int col = cell.getCol();
        return cells[row][col].getMarker();
    }

}
