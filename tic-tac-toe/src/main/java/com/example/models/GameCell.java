package com.example.models;

import com.example.constants.CellMarker;

public class GameCell extends Cell {

    private CellMarker marker = CellMarker.EMPTY;

    public GameCell(int row, int col) {
        super(row, col);
    }

    public GameCell(GameCell other) {
        super(other.getRow(), other.getCol());
        this.marker = other.marker;
    }

    public boolean isOccupied() {
        return this.marker != CellMarker.EMPTY;
    }

    public void setMarker(CellMarker marker) {
        this.marker = marker;
    }

    public void reset() {
        this.marker = CellMarker.EMPTY;
    }

    public CellMarker getMarker() {
        return this.marker;
    }

}
