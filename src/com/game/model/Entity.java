package com.game.model;

public abstract class Entity implements java.io.Serializable {
    protected String name;
    protected String description;

    public Entity(String name, String description){
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}


