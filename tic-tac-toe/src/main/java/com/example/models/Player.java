package com.example.models;

import com.example.constants.CellMarker;

public class Player {
    private int id;
    private CellMarker marker;

    public Player(int id, CellMarker marker) {
        this.id = id;
        this.marker = marker;
    }

    public int getId() {
        return id;
    }

    public CellMarker getMarker() {
        return marker;
    }

    @Override
    public String toString() {
        return String.format("Player(id:%d , mark:%s)", id, marker);
    }

}
