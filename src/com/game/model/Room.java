package com.game.model;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

/**
 * Комната — место.
 */
public class Room implements java.io.Serializable {
    private String name;
    private String description;
    private Map<String, Room> exits; // напрвлениия к комнатам
    private List<Item> items;
    private Monster monster;

    public Room(String name, String description) {
        this.name=name;
        this.description=description;
        this.exits = new HashMap<>();
        this.items = new ArrayList<>();
        this.monster=null;
    }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public void setExit(String direction, Room neighbor) {
        exits.put(direction.toLowerCase(), neighbor);
    }
    public Room getExit(String direction) {
        return exits.get(direction.toLowerCase());
    }
    public String getExitsString() {
        return String.join(", ", exits.keySet());
    }
    public List<Item> getItems() { return items; }
    public void addItem(Item item) { items.add(item); }
    public Monster getMonster() { return monster; }
    public void setMonster(Monster m) { this.monster=m; }
}
