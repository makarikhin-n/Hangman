import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class Helper {

    private static final Scanner scanner = new Scanner(System.in);

    private static final int MAX_NUM_ERRORS = 7;
    private static final char maskForGuessed = '@';

    private static List<Character> allErrors = new ArrayList<>();
    private static Set<Character> usedLetters = new HashSet<>();

    private static boolean isTheEnd = true;


    public List<Character> getRandomWord() {

        Random random = new Random();
        List<String> dict = new ArrayList<>();
        List<Character> wordFromDict = new ArrayList<>();

        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("other/singular.txt")) {

            if (inputStream == null) {
                throw new RuntimeException("Файл 'other/singular.txt' не найден в ресурсах");
            }

            String temp = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
            dict = List.of(temp.split("\n"));

            temp = dict.get(random.nextInt(dict.size()));

            for (char letter : temp.toUpperCase().toCharArray()) {
                wordFromDict.add(letter);
            }

            return wordFromDict;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void showResults(int errorCounter, List<Character> wordMask) {
        System.out.println("- - - - - H A N G M A N - - - - -");

        System.out.printf("О Ш И Б О К : %d ИЗ %d%n", errorCounter, MAX_NUM_ERRORS);

        System.out.print("С Л О В О : ");
        for (char letter : wordMask) {
            System.out.print(letter + " ");
        }
        System.out.println();

        System.out.println("О Ш И Б К И : " + allErrors);
    }

    public void showHangman(int errorCounter) {
        String[] partHangman = new String[7];
        Arrays.fill(partHangman, "");

        if (errorCounter >= 1) {
            partHangman[6] = "=========";
        } if (errorCounter >= 2) {
            partHangman[0] = "     +";
            partHangman[1] = "     |";
            partHangman[2] = "     |";
            partHangman[3] = "     |";
            partHangman[4] = "     |";
            partHangman[5] = "     |";
        } if (errorCounter >= 3) {
            partHangman[0] = " +---+";
        } if (errorCounter >= 4) {
            partHangman[1] = " |   |";
        } if (errorCounter >= 5) {
            partHangman[2] = " O   |";
        } if (errorCounter >= 6) {
            partHangman[3] = "/|\\  |";
        } if (errorCounter == MAX_NUM_ERRORS) {
            partHangman[4] = "/ \\  |";
        }

        for (String s : partHangman) {
            System.out.println(s);
        }
    }

    public int giveAnswer(List<Character> word, List<Character> wordMask, int errorCounter) {

        if (isTheEnd) {
            char letter;
            boolean isError = true;

            do {

                System.out.print("Введите сюда букву: ");

                String str = scanner.nextLine();
                str = str.toUpperCase();

                System.out.println();

                letter = str.charAt(0);

            } while (checkTheInput(letter));

            for (int index = 0; index < word.size(); index++) {
                if (letter == word.get(index)) {

                    usedLetters.add(letter);

                    wordMask.set(index, letter);
                    word.set(index, maskForGuessed);

                    isError = false;
                }
            }

            if (isError) {
                errorCounter++;
                allErrors.add(letter);
            }

            return errorCounter;

        } else {
            return 0;
        }
    }

    public boolean checkTheInput(char letter) {
        if (1040 <= letter && letter <= 1071) {

            if (allErrors.contains(letter)) {
                System.out.println("Внимательно посмотрите в список ошибок и повторите попытку ...");
                return true;
            } else if (usedLetters.contains(letter)) {
                System.out.println("Такую буквы вы уже нашли ...");
                return true;
            } else {
                return false;
            }

        } else {
            System.out.println("Переключитесь на кириллицу и повторите попытку ...");
            return true;
        }
    }

    public boolean checkTheCurrentState(int errorCounter, int needToGuess, List<Character> word) {

        if (isTheEnd) {
            int guessed = 0;
            for (char letter : word) {
                if (maskForGuessed == letter) {
                    guessed++;
                }
            }

            if (Objects.equals(guessed, needToGuess) && errorCounter < MAX_NUM_ERRORS) {

                System.out.println("ИГРА ОКОНЧЕНА. ВЫ ПОБЕДИЛИ!");
                System.out.print("Нажмите Enter для продолжения ...");
                scanner.nextLine();

                isTheEnd = false;

            } else if (errorCounter == MAX_NUM_ERRORS) {

                System.out.println("ИГРА ОКОНЧЕНА. ВЫ ПРОИГРАЛИ :(");
                System.out.print("Нажмите Enter для продолжения ...");
                scanner.nextLine();

                isTheEnd = false;

            }

            return true;

        } else {
            return false;
        }
    }

    public void resetAllStaticVal() {
        isTheEnd = true;
        usedLetters.clear();
        allErrors.clear();
    }
}
