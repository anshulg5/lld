package com.example.models;

import java.util.List;

public class GameState {
    private final GameBoard gameBoard;
    private final List<Player> players;
    private final int nextPlayerIdx;
    // int numMoves;

    private GameState prevGameState = null;
    private GameState nextGameState = null;

    public GameBoard getGameBoard() {
        return gameBoard;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public GameState getPrevGameState() {
        return prevGameState;
    }

    public GameState getNextGameState() {
        return nextGameState;
    }

    public GameState(GameBoard gameBoard, List<Player> players, int nextPlayerIdx, GameState prevGameState) {
        this.gameBoard = gameBoard;
        this.players = players;
        this.nextPlayerIdx = nextPlayerIdx;
        this.prevGameState = prevGameState;
        prevGameState.setNextGameState(this);
    }

    public GameState(GameBoard gameBoard, List<Player> players) {
        this.gameBoard = gameBoard;
        this.players = players;
        this.nextPlayerIdx = 0;
    }

    public void setNextGameState(GameState nextGameState) {
        this.nextGameState = nextGameState;
    }

    public int getNextPlayerIdx() {
        return nextPlayerIdx;
    }

}
