package com.game.core;

import java.io.*;
import com.game.model.GameState;

/**
 * Класс для сохранения/загрузки состояния игры.
 */
public class SaveLoad {

    /**
     * Сохраняет состояние игры в файл
     */
    public static void save(GameState state, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(state);
            System.out.println("Игра успешно сохранена в " + filename);
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении: " + e.getMessage());
        }
    }

    /**
     * Загружает состояние игры из файла
     */
    public static GameState load(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            System.out.println("Игра успешно загружена из " + filename);
            return (GameState) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Ошибка загрузки: " + e.getMessage());
            return null;
        }
    }
}