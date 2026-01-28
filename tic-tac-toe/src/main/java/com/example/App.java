package com.example;

import java.util.List;

import com.example.constants.CellMarker;
import com.example.constants.GameStatus;
import com.example.models.Cell;
import com.example.models.Player;
import com.example.services.GameManager;
import com.example.strategies.SimpleWinStrategy;
import com.example.views.ConsoleStateDisplay;
import com.example.views.StateDisplay;

public class App {
    public static void main(String[] args) {
        Player player1 = new Player(1, CellMarker.X);
        Player player2 = new Player(2, CellMarker.O);
        StateDisplay display = new ConsoleStateDisplay();
        GameManager gameManager = new GameManager(3, List.of(player1, player2), new SimpleWinStrategy());

        while (gameManager.getGameStatus() == GameStatus.IN_PROGRESS) {
            String input = prompt();
            try {
                switch (input) {
                    case "1":
                        Cell cell = getCellPrompt();
                        gameManager.playNextMove(cell);
                        break;
                    case "2":
                        gameManager.redoMove();
                        break;
                    case "3":
                        gameManager.undoMove();
                        break;
                    case "4":
                        gameManager.endGame();
                    default:
                        break;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            display.display(gameManager.getGameState());
        }

        System.out.println("Game status: " + gameManager.getGameStatus());
        System.out.println("Game winner: " + gameManager.getWinner());
    }

    private static Cell getCellPrompt() {
        String prompString = "\nEnter cell:";
        String[] input = System.console().readLine(prompString).trim().split(" ");
        return new Cell(Integer.parseInt(input[0]), Integer.parseInt(input[1]));

    }

    private static String prompt() {
        String promptString = """
                \nEnter your choice:\n
                1. Make Move\n
                2. Redo Move\n
                3. Undo Move\n
                4. Exit Game\n
                """;
        String input = System.console().readLine(promptString);
        return input;
    }
}