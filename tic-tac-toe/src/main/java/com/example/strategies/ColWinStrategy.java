package com.example.strategies;

import com.example.constants.CellMarker;
import com.example.exceptions.InvalidCellException;
import com.example.models.Cell;
import com.example.models.GameBoard;
import com.example.models.GameState;

public class ColWinStrategy implements WinStrategy {

    @Override
    public boolean checkWin(GameState gameState) {
        GameBoard gameBoard = gameState.getGameBoard();
        int size = gameBoard.getSize();

        try {
            for (int col = 0; col < size; ++col) {
                CellMarker currMarker;
                currMarker = gameBoard.getMarker(new Cell(0, col));
                if (currMarker == null || currMarker == CellMarker.EMPTY)
                    continue;
                boolean sameColMarker = true;
                for (int row = 1; row < size; ++row) {
                    if (gameBoard.getMarker(new Cell(row, col)) != currMarker) {
                        sameColMarker = false;
                        break;
                    }
                }
                if (sameColMarker)
                    return true;
            }
        } catch (InvalidCellException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

}
