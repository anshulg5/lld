package com.example.constants;

public enum CellMarker {
    X("X"),
    O("O"),
    H("#"),
    EMPTY("_");

    private final String symbol;

    private CellMarker(String string) {
        this.symbol = string;
    }

    @Override
    public String toString() {
        return symbol;
    }
}
