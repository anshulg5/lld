package com.example.services;

import java.util.List;

import com.example.constants.GameStatus;
import com.example.exceptions.InvalidMoveException;
import com.example.models.Cell;
import com.example.models.GameBoard;
import com.example.models.GameState;
import com.example.models.Player;
import com.example.strategies.WinStrategy;

public class GameManager {
    private GameState currGameState;
    // private final GameBoard gameBoard;
    // private final List<Player> players;
    // private int currPlayerIdx;

    private GameStatus gameStatus;
    private final WinStrategy winStrategy;
    private Player winner;

    public Player getWinner() {
        return winner;
    }

    public GameStatus getGameStatus() {
        return gameStatus;
    }

    public GameManager(int boardSize, List<Player> players, WinStrategy winStrategy) {
        // TODO: shape for players not set
        this.currGameState = new GameState(new GameBoard(boardSize), players);
        this.winStrategy = winStrategy;
        this.gameStatus = GameStatus.IN_PROGRESS;
    }

    public void playNextMove(Cell cell) throws InvalidMoveException {
        GameBoard gameBoard = currGameState.getGameBoard().createCopy();
        // List.copyOf creating unmodifiable list. The only motive to store players in
        // gamestate was if players differed across gamestates.
        // But can't change list if it's unmodifiable
        List<Player> players = List.copyOf(currGameState.getPlayers());
        // players.remove(0); // not supported
        int currPlayerIdx = currGameState.getNextPlayerIdx();
        gameBoard.setCell(cell, players.get(currPlayerIdx).getMarker());

        int nextPlayerIdx = (currPlayerIdx + 1) % players.size();
        currGameState = new GameState(gameBoard, players, nextPlayerIdx, currGameState);

        updateGameStatus(currGameState, currPlayerIdx);
    }

    private void updateGameStatus(GameState gameState, int currPlayerIdx) {
        if (winStrategy.checkWin(gameState)) {
            gameStatus = GameStatus.WIN;
            winner = gameState.getPlayers().get(currPlayerIdx);
        } else if (gameState.getGameBoard().allCellsSet())
            gameStatus = GameStatus.DRAW;
    }

    public void undoMove() throws InvalidMoveException {
        if (currGameState.getPrevGameState() == null)
            throw new InvalidMoveException("no previous move present");
        currGameState = currGameState.getPrevGameState();
    }

    public void redoMove() throws InvalidMoveException {
        if (currGameState.getNextGameState() == null)
            throw new InvalidMoveException("no next move present");
        currGameState = currGameState.getNextGameState();
    }

    // TODO: should we return dto for currGameState?
    // TODO: avoid returing ref to curGameState, should return copy (or dto)
    public GameState getGameState() {
        return currGameState;
    }

    public void endGame() {
        this.gameStatus = GameStatus.END;
    }
}
