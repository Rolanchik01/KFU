import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AccountRegistry registry = new AccountRegistry();
        Account current = null;

        while (true) {
            System.out.println("\n--- МЕНЮ ---");
            System.out.println("1. Регистрация");
            System.out.println("2. Вход");
            System.out.println("3. Открыть уроки");
            System.out.println("4. Промокод");
            System.out.println("5. Аккаунты и выручка");
            System.out.println("0. Завершить");
            System.out.print("Выберите команду: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Введите логин: ");
                    String regLogin = scanner.nextLine();
                    System.out.print("Введите код: ");
                    String regCode = scanner.nextLine();
                    System.out.print("Введите тариф (FREE/PREMIUM): ");
                    String tariff = scanner.nextLine();

                    boolean isPremium;
                    if (tariff.equalsIgnoreCase("PREMIUM")) {
                        isPremium = true;
                    } else if (tariff.equalsIgnoreCase("FREE")) {
                        isPremium = false;
                    } else {
                        System.out.println("Неизвестный тариф. Регистрация отменена.");
                        break;
                    }

                    boolean regSuccess = registry.register(regLogin, regCode, isPremium);
                    System.out.println(regSuccess ? "Успешная регистрация!" : "Ошибка регистрации (занят логин или неверный формат).");
                    break;

                case 2:
                    System.out.print("Введите логин: ");
                    String logLogin = scanner.nextLine();
                    System.out.print("Введите код: ");
                    String logCode = scanner.nextLine();

                    Account foundAccount = registry.findByLogin(logLogin);

                    if (foundAccount != null && foundAccount.authenticate(logCode)) {
                        current = foundAccount;
                        System.out.println("Вход выполнен успешно!");
                    } else {
                        current = null;
                        System.out.println("Ошибка входа (неверный логин/код или аккаунт заблокирован).");
                    }
                    break;

                case 3:
                    if (current == null) {
                        System.out.println("Сначала выполните вход!");
                        break;
                    }
                    System.out.print("Сколько уроков открыть? ");
                    int lessonsCount = scanner.nextInt();
                    scanner.nextLine();

                    if (current.useLesson(lessonsCount)) {
                        System.out.println("Уроки успешно открыты!");
                    } else {
                        System.out.println("Ошибка: превышен дневной лимит или неверное количество.");
                    }
                    break;

                case 4:
                    if (current == null) {
                        System.out.println("Сначала выполните вход!");
                        break;
                    }
                    if (current instanceof PromoApplicable) {
                        PromoApplicable promoAccount = (PromoApplicable) current;
                        System.out.print("Введите промокод: ");
                        String promo = scanner.nextLine();

                        if (promoAccount.applyPromo(promo)) {
                            System.out.println("Промокод применен! Скидка 20%.");
                        } else {
                            System.out.println("Ошибка: неверный промокод, уже использован или аккаунт заблокирован.");
                        }
                    } else {
                        System.out.println("Для вашего тарифа промокоды недоступны.");
                    }
                    break;

                case 5:
                    System.out.println("\n--- СПИСОК АККАУНТОВ ---");
                    for (int i = 0; i < registry.getCount(); i++) {
                        Account acc = registry.getAccount(i);
                        System.out.println("Логин: " + acc.getLogin() +
                                " | Статус: " + acc.getStatus() +
                                " | Уроков: " + acc.getUsedLessons() + "/" + acc.getDailyLimit() +
                                " | Цена: " + acc.getMonthlyPrice() + " руб.");
                    }
                    System.out.println("------------------------");
                    System.out.println("Общая выручка: " + registry.calculateMonthlyRevenue() + " руб.");
                    break;

                case 6:
                    current = null;
                    System.out.println("Вы вышли из аккаунта.");
                    break;

                case 0:
                    current = null;
                    System.out.println("Программа завершена.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Неизвестная команда. Попробуйте снова.");
            }
        }
    }
}