package Level3;

import Level1.LevelOne;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

import static Level3.DFA_TableParser.parse;

public class LevelThree {
    public static final String levelTitleColor = "\u001B[3;30;44m";
    public static final String resetColor = "\u001B[0m";
    private static final String REGEX = "[A-Z]+_?([A-Z0-9]+)";

    static ArrayList<String> fileLines (String fileName) {
        ArrayList<String> strings = new ArrayList<>();
        try (InputStream is = LevelOne.class.getResourceAsStream("/" + fileName);
             BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            String line;
            while ((line = br.readLine()) != null) {
                strings.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return strings;
    }

    public static void mainLevelThree() {
        System.out.println(levelTitleColor + "<<< Рівень 3: Скінченний автомат (Таблиця) >>>" +
                resetColor);

        System.out.println("Розпізнавання слів: " + REGEX + ". Роздільники: $ або @");

        ArrayList<String> lines = fileLines("Level3/DataFileLevel3.txt");

        for (String line : lines) {
            boolean isValid = parse(line);

            System.out.println("\n─────────────────────────────────────────────────");
            System.out.printf("Рядок \"%s\"\nє ", line);
            if (isValid) {
                System.out.println("ПРАВИЛЬНИМ (всі слова розпізнано).");
            } else {
                System.out.println("НЕПРАВИЛЬНИМ (помилка розпізнавання).");
            }
            System.out.println("─────────────────────────────────────────────────");
        }
    }
}
