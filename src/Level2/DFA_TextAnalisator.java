package Level2;

import States.State;

public class DFA_TextAnalisator {
    public static boolean parse(String input) {
        State currentState = State.START;

        if (input == null || input.isEmpty()) {
            System.out.println("Рядок порожній.");
            return false;
        }

        System.out.println("\n--- Процес розпізнавання ---");
        System.out.println("┌─────────┬────────────────────────────────┐");

        System.out.printf("│ %-7s │ %-30s │\n", "Символ", "Поточний стан");
        System.out.println("├─────────┼────────────────────────────────┤");

        int lineLength = 0;
        for (int i = 0; i < input.length(); i++) {
            char symbol = input.charAt(i);
            lineLength = currentState.name().length() + 4;
            System.out.printf("│   '%c'   │ %s -> ", symbol, currentState);

            switch (currentState) {
                case START:
                    if (symbol >= 'A' && symbol <= 'Z') {
                        currentState = State.ID_PART1;
                    } else {
                        currentState = State.ERROR;
                    }
                    break;

                case ID_PART1:
                    if (symbol >= 'A' && symbol <= 'Z') {
                        // Залишаємось у Q1, продовжуючи [A-Z]+
                        currentState = State.ID_PART1; // неявно
                    } else if (symbol == '_') {
                        currentState = State.UNDERSCORE;
                    } else if (symbol >= '0' && symbol <= '9') {
                        // Перехід до другої частини, яка складається з цифр (без '_')
                        currentState = State.ID_PART2;
                    } else {
                        currentState = State.ERROR;
                    }
                    break;

                case UNDERSCORE:
                    // Після '_' має йти [A-Z] або [0-9]
                    if ((symbol >= 'A' && symbol <= 'Z') || (symbol >= '0' && symbol <= '9')) {
                        currentState = State.ID_PART2;
                    } else {
                        currentState = State.ERROR;
                    }
                    break;

                case ID_PART2:
                    // Продовження другої частини [A-Z]+ або \d+
                    if ((symbol >= 'A' && symbol <= 'Z') || (symbol >= '0' && symbol <= '9')) {
                        // currentState = State.Q3_ID_PART2; // неявно
                    } else {
                        currentState = State.ERROR;
                    }
                    break;

                case ACCEPT:
                    // Цей стан досягається лише в кінці рядка, але для повноти
                    // будь-який символ тут означає помилку, якщо ми ще не закінчили
                    currentState = State.ERROR;
                    break;
                case ERROR:
                    // Якщо ми потрапили в помилку, залишаємось у ній
                    break;
            }

            lineLength += currentState.name().length();
            System.out.println(currentState + " ".repeat(31 - lineLength) + "│");
            if (currentState == State.ERROR) {
                return false;
            }
        }
        System.out.println("└─────────┴────────────────────────────────┘");

        // Перевірка фінального стану після обробки всього рядка
        // Рядок прийнято, якщо ми закінчили в Q1 (тільки [A-Z]+) або Q3 (повний ідентифікатор)
        return currentState == State.ID_PART1 || currentState == State.ID_PART2;
    }
}
