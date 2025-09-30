import com.game.core.Game;
import com.game.core.InvalidCommandException;

public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        try {
            game.start();
        } catch (InvalidCommandException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println("Игра завершена. Спасибо за игру!");
    }
}
