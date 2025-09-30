package com.game.model;

public class Monster extends Entity implements java.io.Serializable {
    private int hp;
    private int damage;
    private Item loot;

    public Monster(String name, String description, int hp, int damage, Item loot) {
        super(name, description);
        this.hp = hp;
        this.damage = damage;
        this.loot=loot;
    }
    public int getHp(){ return hp; }
    public void decreaseHp(int damage) {
        hp -= damage;
        if (hp<0) hp=0;
    }
    public boolean isDead() {
        return hp<=0;
    }
    public int getDamage() { return damage; }
    public Item getLoot() {return loot;}
}


