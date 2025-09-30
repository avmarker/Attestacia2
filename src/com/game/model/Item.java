package com.game.model;

public abstract class Item extends Entity implements java.io.Serializable {
    public Item(String name, String description){
        super(name, description);
    }

    /**
     * Использование предмета — по умолчанию ничего не делает.
     */
    public void apply(Player player) {
        // по умолчанию — ничего
    }
}


