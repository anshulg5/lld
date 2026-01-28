package com.example.models;

import com.example.constants.CellMarker;

public class GameCell extends Cell {

    private Player player;

    public GameCell(int row, int col) {
        super(row, col);
    }

    public GameCell(GameCell other) {
        super(other.getRow(), other.getCol());
        this.player = other.player;
    }

    public boolean isOccupied() {
        return this.player != null;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void reset() {
        this.player = null;
    }

    public CellMarker getMarker() {
        return player == null ? CellMarker.EMPTY : player.getMarker();
    }

}
