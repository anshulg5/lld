package com.example.strategies;

import java.util.List;

import com.example.models.GameState;

public class SimpleWinStrategy implements WinStrategy {
    List<WinStrategy> winStrategies;

    public SimpleWinStrategy() {
        winStrategies = List.of(new RowWinStrategy(), new ColWinStrategy(), new DiagonalWinStrategy());
    }

    @Override
    public boolean checkWin(GameState gameState) {
        return winStrategies.stream().anyMatch(strategy -> strategy.checkWin(gameState));
    }
}
