package com.example.strategies;

import com.example.constants.CellMarker;
import com.example.exceptions.InvalidCellException;
import com.example.models.Cell;
import com.example.models.GameBoard;
import com.example.models.GameState;

public class DiagonalWinStrategy implements WinStrategy {

    @Override
    public boolean checkWin(GameState gameState) {
        try {
            return checkMainDiagonal(gameState) || checkOtherDiagonal(gameState);
        } catch (InvalidCellException e) {
            throw new RuntimeException(e);
        }
    }

    private boolean checkMainDiagonal(GameState gameState) throws InvalidCellException {
        GameBoard gameBoard = gameState.getGameBoard();
        int size = gameBoard.getSize();
        CellMarker currMarker = gameBoard.getMarker(new Cell(0, 0));
        if (currMarker == null || currMarker == CellMarker.EMPTY)
            return false;
        for (int row = 1; row < size; ++row) {
            if (gameBoard.getMarker(new Cell(row, row)) != currMarker)
                return false;
        }
        return true;
    }

    private boolean checkOtherDiagonal(GameState gameState) throws InvalidCellException {
        GameBoard gameBoard = gameState.getGameBoard();
        int size = gameBoard.getSize();
        CellMarker currMarker = gameBoard.getMarker(new Cell(0, size - 1));
        if (currMarker == null || currMarker == CellMarker.EMPTY)
            return false;
        for (int row = 1; row < size; ++row) {
            if (gameBoard.getMarker(new Cell(row, size - 1 - row)) != currMarker)
                return false;
        }
        return true;
    }

}
