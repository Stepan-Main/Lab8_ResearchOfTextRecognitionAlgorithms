package Level3;

import States.State.*;

import static States.State.*;

public class DFA_TableParser {

    // Таблиця переходів [Поточний стан (State.ordinal())][Тип символу] -> Новий стан (State.ordinal())
    // Типи символів 0: [A-Z], 1: [0-9], 2: '_', 3: '$' або '@', 4: Інші
    private static final int[][] TRANSITION_TABLE = {
            /* [A-Z]       [0-9]       '_'         [$,@]       Інші       */
            /* 0: START      */ {ID_PART1.ordinal(), ERROR.ordinal(), ERROR.ordinal(), ERROR.ordinal(), ERROR.ordinal()},
            /* 1: ID_PART1   */ {ID_PART1.ordinal(), ID_PART2.ordinal(), UNDERSCORE.ordinal(), ACCEPT.ordinal(), ERROR.ordinal()},
            /* 2: UNDERSCORE */ {ID_PART2.ordinal(), ID_PART2.ordinal(), ERROR.ordinal(), ERROR.ordinal(), ERROR.ordinal()},
            /* 3: ID_PART2   */ {ID_PART2.ordinal(), ID_PART2.ordinal(), ERROR.ordinal(), ACCEPT.ordinal(), ERROR.ordinal()},
            /* 4: ACCEPT     */ {ID_PART1.ordinal(), ERROR.ordinal(), ERROR.ordinal(), ACCEPT.ordinal(), ERROR.ordinal()},
            /* 5: ERROR      */ {ERROR.ordinal(), ERROR.ordinal(), ERROR.ordinal(), ERROR.ordinal(), ERROR.ordinal()}
    };

    // Визначення типу символу (логіка залишилася без змін)
    private static int getSymbolType(char symbol) {
        if (symbol >= 'A' && symbol <= 'Z') {
            return 0; // [A-Z]
        } else if (symbol >= '0' && symbol <= '9') {
            return 1; // [0-9]
        } else if (symbol == '_') {
            return 2; // '_'
        } else if (symbol == '$' || symbol == '@') {
            return 3; // Роздільники
        } else {
            return 4; // Інші символи
        }
    }

    // Синтаксичний аналізатор на основі таблиці переходів.
    // Аналізує весь рядок, включаючи роздільники.
    public static boolean parse(String input) {
        // Починаємо зі стану START, використовуючи його порядковий номер
        int currentStateOrdinal = START.ordinal();

        System.out.println("\n--- Процес розпізнавання за таблицею переходів ---");
        System.out.println("┌─────────┬────────────────────────────────┐");

        System.out.printf("│ %-7s │ %-30s │\n", "Символ", "Поточний стан");
        System.out.println("├─────────┼────────────────────────────────┤");


        for (int i = 0; i < input.length(); i++) {
            int lineLength = 0;
            char symbol = input.charAt(i);
            int symbolType = getSymbolType(symbol);

            // Якщо поточний стан ACCEPT, це означає, що ми щойно обробили роздільник
            // або закінчили розпізнавання слова. Нам потрібно перейти до START для нового слова.
            if (currentStateOrdinal == ACCEPT.ordinal()) {
                // Відновлюємо логіку, щоб обробляти роздільник як символ переходу
                currentStateOrdinal = START.ordinal();

                // Якщо символ є роздільником, обробляємо його інакше,
                // щоб уникнути помилки, але перевірка була спрощена.
                // Краще дозволити DFA повністю обробляти роздільник через таблицю.

                // Виводимо, що ми починаємо нове розпізнавання
                System.out.printf("│         │   [Нове слово]                 │\n");
                System.out.printf("│   '%c'   │ %d (ACCEPT) -> %d (START)        │\n",
                        symbol,
                        ACCEPT.ordinal(),
                        START.ordinal());
            }

            // Визначаємо наступний стан
            int nextStateOrdinal = TRANSITION_TABLE[currentStateOrdinal][symbolType];

            System.out.printf("│   '%c'   │ %d (%s) -> %d (%s)",
                    symbol,
                    currentStateOrdinal,
                    values()[currentStateOrdinal].name(),
                    nextStateOrdinal,
                    values()[nextStateOrdinal].name());

            lineLength += values()[currentStateOrdinal].name().length() +
                    values()[nextStateOrdinal].name().length();
            System.out.println(" ".repeat(19 - lineLength) + "│");

            currentStateOrdinal = nextStateOrdinal;

            if (currentStateOrdinal == ERROR.ordinal()) {
                return false;
            }
        }
        System.out.println("└─────────┴────────────────────────────────┘");
        // Рядок вважається ПРАВИЛЬНИМ, якщо останнє слово було повністю розпізнано.
        // Це означає, що ми закінчили в ID_PART1, ID_PART2 (щойно розпізнали слово)
        // або ACCEPT (щойно розпізнали роздільник після слова).
        return currentStateOrdinal == ID_PART1.ordinal() ||
                currentStateOrdinal == ID_PART2.ordinal() ||
                currentStateOrdinal == ACCEPT.ordinal();
    }
}
