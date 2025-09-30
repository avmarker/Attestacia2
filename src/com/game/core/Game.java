package com.game.core;

import com.game.model.*;

import java.util.List;
import java.util.Scanner;

/**
 * Основной класс игры.
 */
public class Game {
    private Player player;
    private List<Room> world; // список комнат
    private boolean running = true;

    public void start() throws InvalidCommandException {
        initWorld();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Добро пожаловать! Введите команды.");

        while (running) {
            System.out.print("> ");
            String input = scanner.nextLine();
            Command command = new Command(input);
            try {
                switch (command.name) {
                    case "look":
                        doLook();
                        break;
                    case "move":
                        doMove(command.args);
                        break;
                    case "take":
                        doTake(command.args);
                        break;
                    case "inventory":
                        doInventory();
                        break;
                    case "use":
                        doUse(command.args);
                        break;
                    case "fight":
                        doFight();
                        break;
                    case "save":
                        SaveLoad.save(new GameState(player), command.args);
                        break;
                    case "load":
                        GameState gState = SaveLoad.load(command.args);
                        if (gState != null) {
                            this.player = gState.getPlayer();
                        }
                        break;
                    case "gc-stats":
                        doGc();
                        break;
                    case "about":
                        System.out.println("Это простая RPG-игра. Создает игроков, комнаты, монстров и предметы.");
                        break;
                    case "exit":
                        running = false;
                        break;
                    default:
                        throw new InvalidCommandException("Неизвестная команда");
                }
            } catch (InvalidCommandException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        scanner.close();
        System.out.println("Выход из игры...");
    }

    private void initWorld() {
        // Здесь создаем простой мир
        this.world = WorldInfo.createWorld();

        // Стартовая комната — первая в списке
        Room startRoom = this.world.get(0);
        player = new Player("Герой", "Опытный боец", 30, startRoom);
        System.out.println("Создан персонаж: " + player.getName() + ", HP: " + player.getHp());
    }

    private void doLook() {
        Room room = player.getCurrentRoom();
        System.out.println(room.getName()+ ": " + room.getDescription());
        System.out.println("Выходы: " + room.getExitsString());
        if (!room.getItems().isEmpty()) {
            System.out.println("Предметы:");
            for (Item item: room.getItems()) {
                System.out.println(" - " + item.getName());
            }
        }
        if (room.getMonster() != null) {
            System.out.println("В комнате монстр: " + room.getMonster().getName() + " (HP: " + room.getMonster().getHp() + ")");
        }
    }

    private void doMove(String args) throws InvalidCommandException {
        String dir = args.toLowerCase();
        Room current = player.getCurrentRoom();
        Room next = current.getExit(dir);
        if (next == null) throw new InvalidCommandException("Нет выхода в сторону " + dir);
        player.setCurrentRoom(next);
        System.out.println("Вы переместились: " + next.getName());
        doLook();
    }

    private void doTake(String itemName) throws InvalidCommandException {
        Room room = player.getCurrentRoom();
        Item toRemove=null;
        for (Item item: room.getItems()) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                toRemove = item;
                break;
            }
        }
        if (toRemove==null) throw new InvalidCommandException("Не найден предмет "+itemName);
        room.getItems().remove(toRemove);
        player.addItem(toRemove);
        System.out.println("Взято: " + toRemove.getName());
    }

    private void doInventory() {
        System.out.println("Ваш инвентарь:");
        player.getInventory().stream()
                .collect(java.util.stream.Collectors.groupingBy(Item::getClass))
                .forEach((clazz, items) -> {
                    String klasName = clazz.getSimpleName();
                    System.out.println(klasName + ":");
                    items.stream()
                            .sorted((i1, i2) -> i1.getName().compareToIgnoreCase(i2.getName()))
                            .forEach(i -> System.out.println("  " + i.getName()));
                });
    }

    private void doUse(String itemName) throws InvalidCommandException {
        Item itemToUse = null;
        for (Item item : player.getInventory()) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                itemToUse = item;
                break;
            }
        }
        if (itemToUse == null) throw new InvalidCommandException("Предмет " + itemName + " не найден");
        itemToUse.apply(player);
        // например, если зелье, оно исчезает после
        if (itemToUse instanceof Potion) {
            player.getInventory().remove(itemToUse);
            System.out.println("Предмет " + itemToUse.getName() + " использован и удален из инвентаря");
        }
    }

    private void doFight() {
        Room room = player.getCurrentRoom();
        Monster monster = room.getMonster();

        if (monster==null) {
            System.out.println("Нет врага для боя");
            return;
        }

        System.out.println("Начинаем бой с: " + monster.getName());
        while (!monster.isDead() && player.getHp()>0) {
            int damagePlayer = 5;
            monster.decreaseHp(damagePlayer);
            System.out.println("Вы бьёте на 5, HP монстра: " + monster.getHp());

            if (monster.isDead()) {
                System.out.println("Победа! Вы получили: " + (monster.getLoot()!=null?monster.getLoot().getName():"ничего"));
                if (monster.getLoot()!=null)
                    room.addItem(monster.getLoot());
                room.setMonster(null);
                break;
            }

            // ответ монстра
            player.setHp(player.getHp() - monster.getDamage());
            System.out.println("Монстр отвечает: " + monster.getDamage() + ". Ваше HP: " + player.getHp());
            if (player.getHp() <= 0) {
                System.out.println("Вы погибыете...");
                running=false;
                break;
            }
        }
    }

    private void doGc() {
        Runtime rt = Runtime.getRuntime();
        System.out.println("Использованная память: " + (rt.totalMemory() - rt.freeMemory())/1024 + " KB");
        System.out.println("Свободная память: " + rt.freeMemory()/1024 + " KB");
        System.out.println("Общая память: " + rt.totalMemory()/1024 + " KB");
    }
}