package com.example.strategies;

import com.example.models.GameState;

public interface WinStrategy {

    boolean checkWin(GameState gameState);

}
