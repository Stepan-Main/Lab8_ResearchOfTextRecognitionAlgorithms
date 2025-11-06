package Level2;

import java.util.Scanner;

import static Level2.DFA_TextAnalisator.parse;

public class LevelTwo {
    public static final String levelTitleColor = "\u001B[3;30;44m";
    public static final String resetColor = "\u001B[0m";

    public static void mainLevelTwo() {
        System.out.println(levelTitleColor +
                "<<< Рівень 2: Скінченний автомат на Switch >>>" +
                resetColor);

        System.out.println("Розпізнавання образу: [A-Z]+_?([A-Z]+|\\d+)");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть рядок для перевірки: ");
        String input = scanner.nextLine().trim();

        boolean isValid = parse(input);

        System.out.println("\n────────────────────────────────────────────────────");
        System.out.printf("Рядок \"%s\" є ", input);
        if (isValid) {
            System.out.println("ПРАВИЛЬНИМ (розпізнано автоматом).");
        } else {
            System.out.println("НЕПРАВИЛЬНИМ (помилка розпізнавання).");
        }
        System.out.println("────────────────────────────────────────────────────");
        System.out.println();
    }
}
