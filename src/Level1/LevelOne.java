package Level1;

import java.io.*;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LevelOne {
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

    public static void mainLevelOne() {
        System.out.println(levelTitleColor +
                "<<< Рівень 1: Регулярні вирази >>>" +
                resetColor);

        System.out.println("Заданий синтаксис: " + REGEX + "\n");

        // Розбиваємо вміст на окремі слова (рядки)
        Pattern pattern = Pattern.compile(REGEX);

        System.out.println("Файл із словами:");
        System.out.println("┌─────────────────┬──────────────┐");

        System.out.printf("│ %-15s │ %-12s │\n", "Слово", "Розпізнано");
        System.out.println("├─────────────────┼──────────────┤");

        ArrayList<String> lines = fileLines("Level1/DataFileLeve1.txt");

        for (String word : lines) {
            // Використовуємо Matcher.matches(), щоб перевірити відповідність всьому слову
            Matcher matcher = pattern.matcher(word);
            boolean isMatch = matcher.matches();

            String status = isMatch ? "ТАК" : "НІ";
            System.out.printf("│ %-15s │ %-12s │\n", word, status);
        }
        System.out.println("└─────────────────┴──────────────┘");
        System.out.println();
    }
}
