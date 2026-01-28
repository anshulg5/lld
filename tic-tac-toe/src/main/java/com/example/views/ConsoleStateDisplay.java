package com.example.views;

import java.util.List;

import com.example.exceptions.InvalidCellException;
import com.example.models.Cell;
import com.example.models.GameBoard;
import com.example.models.GameState;
import com.example.models.Player;

public class ConsoleStateDisplay implements StateDisplay {

    @Override
    public void display(GameState gameState) {
        System.out.println("\nCurrent Game State:");

        System.out.println("\nBoard:");
        GameBoard gameBoard = gameState.getGameBoard();
        int size = gameBoard.getSize();
        for (int row = 0; row < size; ++row) {
            System.out.println('\t');
            for (int col = 0; col < size; ++col) {
                try {
                    System.out.print(gameBoard.getMarker(new Cell(row, col)) + " ");
                } catch (InvalidCellException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
            System.out.println();
        }

        System.out.println("\nPlayers:");
        List<Player> players = gameState.getPlayers();
        players.forEach(System.out::println);

        System.out.println("\nNext Player: " + players.get(gameState.getNextPlayerIdx()));
    }

}
