package com.example.strategies;

import com.example.constants.CellMarker;
import com.example.exceptions.InvalidCellException;
import com.example.models.Cell;
import com.example.models.GameBoard;
import com.example.models.GameState;

public class RowWinStrategy implements WinStrategy {

    @Override
    public boolean checkWin(GameState gameState) {
        GameBoard gameBoard = gameState.getGameBoard();
        int size = gameBoard.getSize();

        try {
            for (int row = 0; row < size; ++row) {
                CellMarker currMarker;
                currMarker = gameBoard.getMarker(new Cell(row, 0));
                if (currMarker == null || currMarker == CellMarker.EMPTY)
                    continue;
                boolean sameRowMarker = true;
                for (int col = 1; col < size; ++col) {
                    if (gameBoard.getMarker(new Cell(row, col)) != currMarker) {
                        sameRowMarker = false;
                        break;
                    }
                }
                if (sameRowMarker)
                    return true;
            }
        } catch (InvalidCellException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

}
