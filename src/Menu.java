import java.util.*;

public class Menu {

    private static final Scanner scanner = new Scanner(System.in);

    public void startGame() {

        while (true) {
            System.out.print("\033[H\033[2J");

            System.out.println("- - - - - H A N G M A N - - - - -");
            System.out.println("1 - Начать игру");
            System.out.println("2 - Выйти из игры");
            System.out.print("Напишите нужную команду (1,2) сюда: ");

            switch (scanner.nextLine()) {
                case "1":
                    startGameLoop();
                    break;
                case "2":
                    System.out.println("Выход из игры, чтобы продолжить нажмите Enter ...");
                    scanner.nextLine();
                    return;
                default:
                    System.out.println("Необходимо ввести цифру 0 или 1. Попробуйте еще раз ...");
                    scanner.nextLine();
            }
        }

    }

    public void startGameLoop() {

        Helper helper = new Helper();

        int errorCounter = 0;
        char mask = '*';

        List<Character> word = new ArrayList<>(helper.getRandomWord());
        List<Character> wordMask = new ArrayList<>(Collections.nCopies(word.size(),mask));

        final int needToGuess = word.size();

        do {

            System.out.print("\033[H\033[2J");

            helper.showResults(errorCounter, wordMask);
            helper.showHangman(errorCounter);
            errorCounter = helper.giveAnswer(word,wordMask, errorCounter);

        } while (helper.checkTheCurrentState(errorCounter, needToGuess, word));

        helper.resetAllStaticVal();

        System.out.println("Нажмите Enter чтобы вернуться в главное меню ...");
        scanner.nextLine();
    }

}
