package com.game.core;

import com.game.model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Класс, создающий начальный мир (комнаты, предметы, монстры)
 */
public class WorldInfo {

    /**
     * Создает начальный список комнат и их связи.
     */
    public static List<Room> createWorld() {
        // Создадим две комнаты
        Room townSquare = new Room("Каменная площадь", "Площадь с фонтаном");
        Room forest = new Room("Лес", "Шелест листвы и птичий щебет");
        // соединяем их
        townSquare.setExit("north", forest);
        forest.setExit("south", townSquare);

        // создадим предмет
        Potion smallPotion = new Potion("Малое зелье", "Лечит +5 HP", 5);
        // кладем предмет в лес
        forest.addItem(smallPotion);

        // создадим монстра
        Monster wolf = new Monster("Волк", "Злой волк", 10, 1, smallPotion);
        // помещаем монстра в лес
        forest.setMonster(wolf);

        // список комнат
        List<Room> world = new ArrayList<>();
        world.add(townSquare);
        world.add(forest);
        return world;
    }
}
