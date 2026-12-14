package kz.ektu.mwt.lab11.toleuzhanova.dina;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Lab11App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MembershipService service = new MembershipService();
        List<Membership> memberships = createMemberships();

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("===== Лабораторная работа 11, вариант 4 (Система подписок) =====");
            System.out.println("Сегодня: " + LocalDate.now().format(Membership.FORMAT));
            System.out.println("1. Показать все подписки");
            System.out.println("2. Активные подписки на сегодня");
            System.out.println("3. Активные подписки на выбранную дату");
            System.out.println("4. Активные и неактивные подписки на сегодня");
            System.out.println("5. Активные и неактивные подписки на выбранную дату");
            System.out.println("0. Выход");
            System.out.print("Ваш выбор: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        System.out.println("Имя, Тип, Дата начала, Дата окончания");
                        memberships.forEach(System.out::println);
                        break;
                    case "2":
                        printActive(service, memberships, LocalDate.now());
                        break;
                    case "3":
                        printActive(service, memberships, readDate(scanner));
                        break;
                    case "4":
                        printGroups(service, memberships, LocalDate.now());
                        break;
                    case "5":
                        printGroups(service, memberships, readDate(scanner));
                        break;
                    case "0":
                        running = false;
                        System.out.println("Работа завершена");
                        break;
                    default:
                        System.out.println("Ошибка: пункта \"" + choice + "\" нет в меню");
                }
            } catch (DateTimeParseException e) {
                System.out.println("Ошибка: дата должна быть в формате дд.мм.гггг");
            }
        }
    }

    private static List<Membership> createMemberships() {
        return List.of(
                new Membership("Арман Ахметов", LocalDate.of(2026, 9, 1), Period.ofMonths(6), "Фитнес"),
                new Membership("Айгерим Байжанова", LocalDate.of(2026, 11, 20), Period.ofMonths(1), "Бассейн"),
                new Membership("Дмитрий Волков", LocalDate.of(2026, 6, 1), Period.ofMonths(3), "Йога"),
                new Membership("Данияр Жумабеков", LocalDate.of(2025, 12, 20), Period.ofYears(1), "Тренажёрный зал"),
                new Membership("Алина Ким", LocalDate.of(2026, 12, 1), Period.ofWeeks(2), "Танцы"),
                new Membership("Асель Нурланова", LocalDate.of(2027, 1, 10), Period.ofMonths(3), "Бассейн"),
                new Membership("Игорь Петров", LocalDate.of(2025, 3, 1), Period.ofYears(1), "Фитнес"),
                new Membership("Мадина Сагындыкова", LocalDate.of(2026, 10, 16), Period.ofMonths(2), "Йога"),
                new Membership("Ерасыл Тлеуов", LocalDate.of(2026, 12, 10), Period.ofMonths(1), "Тренажёрный зал"),
                new Membership("Камила Абенова", LocalDate.of(2026, 4, 1), Period.ofMonths(6), "Танцы")
        );
    }

    private static LocalDate readDate(Scanner scanner) {
        System.out.print("Введите дату (дд.мм.гггг): ");
        return LocalDate.parse(scanner.nextLine().trim(), Membership.FORMAT);
    }

    private static void printActive(MembershipService service, List<Membership> memberships, LocalDate date) {
        List<Membership> active = service.filterActive(memberships, date);
        System.out.println("Активные подписки на " + date.format(Membership.FORMAT) + ": " + active.size());
        if (active.isEmpty()) {
            System.out.println("Активных подписок нет");
            return;
        }
        System.out.println("Имя, Тип, Дата начала, Дата окончания");
        active.forEach(System.out::println);
    }

    private static void printGroups(MembershipService service, List<Membership> memberships, LocalDate date) {
        Map<Boolean, List<Membership>> groups = service.groupByActivity(memberships, date);
        System.out.println("Дата: " + date.format(Membership.FORMAT));
        System.out.println("Активные (" + groups.get(true).size() + "):");
        groups.get(true).forEach(m -> System.out.println("  " + m));
        System.out.println("Неактивные (" + groups.get(false).size() + "):");
        groups.get(false).forEach(m -> System.out.println("  " + m + " - "
                + m.getOverdueComment(date).orElse("ещё не началась")));
    }
}
