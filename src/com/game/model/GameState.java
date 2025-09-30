package com.game.model;

import java.io.Serializable;

/**
 * Класс для сериализации состояния игры.
 */
public class GameState implements Serializable {
    private Player player;

    public GameState(Player player) {
        this.player=player;
    }
    public Player getPlayer() { return player; }
}


