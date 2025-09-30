package com.game.model;

public class Potion extends Item {
    private int healAmount;

    public Potion(String name, String description, int healAmount) {
        super(name, description);
        this.healAmount = healAmount;
    }

    @Override
    public void apply(Player player) {
        int newHp = Math.min(player.getHp() + healAmount, player.getMaxHp());
        player.setHp(newHp);
        System.out.println("Выпито зелье: +" + healAmount + " HP. Текущее HP: " + newHp);
    }
}
