import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ConsoleMenu {

    private Map<String, MenuCommand> menuItems = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    public void addMenuItem(String key, MenuCommand command) {
        menuItems.put(key, command);
    }

    public void run() {
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();

            // команда help
            if ("help".equalsIgnoreCase(choice)) {
                printHelp();
                continue;
            }

            MenuCommand command = menuItems.get(choice);

            // команда виходу
            if ("0".equals(choice)) {
                if (command != null) {
                    command.execute();
                }
                System.out.println("Завершення роботи програми.");
                break;
            }

            if (command != null) {
                command.execute();
            } else {
                System.out.println("Невірна команда. Введіть 'help' для підказки.");
            }

            System.out.println("-----------------------------------");
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("------КВІТКОВИЙ МАГАЗИН------");
        System.out.println("1. Переглянути каталог квітів");
        System.out.println("2. Додати нову квітку до каталогу");
        System.out.println("3. Створити Букет");
        System.out.println("4. Переглянути всі букети");
        System.out.println("5. Редагувати букет");
        System.out.println("6. Сортувати квіти за свіжістю");
        System.out.println("7. Знайти квітку за діапазоном довжини стебла");
        System.out.println("8. Видалити квітку з каталогу");
        System.out.println("0. Зберегти і Вийти");
        System.out.println("help. Показати підказку");
        System.out.print("Ваш вибір: ");
    }

    private void printHelp() {
        System.out.println("------ДОСТУПНІ КОМАНДИ------");
        for (Map.Entry<String, MenuCommand> entry : menuItems.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue().getDescription());
        }
        System.out.println("help - показати цю підказку");
        System.out.println("0 - зберегти зміни і вийти");
        System.out.println("-----------------------------");
    }
}
