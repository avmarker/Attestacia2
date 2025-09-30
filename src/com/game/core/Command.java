package com.game.core;

public class Command {
    public String name; // имя команды
    public String args; // параметры

    public Command(String input) {
        String[] parts = input.trim().split("\\s+", 2);
        this.name = parts[0].toLowerCase(); // команда в нижнем регистре
        this.args = parts.length > 1 ? parts[1] : ""; // параметры
    }
}

