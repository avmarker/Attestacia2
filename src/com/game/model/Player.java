package com.game.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Игрок — главный персонаж.
 */
public class Player extends Entity implements java.io.Serializable {
    private int hp;
    private int maxHp;
    private List<Item> inventory;
    private Room currentRoom;

    public Player(String name, String description, int maxHp, Room startRoom) {
        super(name, description);
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.inventory = new ArrayList<>();
        this.currentRoom = startRoom;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = Math.min(hp, maxHp);
        if (this.hp < 0) this.hp=0;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public List<Item> getInventory() {
        return inventory;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public void setCurrentRoom(Room room) {
        this.currentRoom = room;
    }

    public void addItem(Item item){
        inventory.add(item);
    }

    public boolean removeItem(Item item){
        return inventory.remove(item);
    }
}


