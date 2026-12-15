public class Main {
    public static void main(String[] args) {
        // 1. Создаем микроб с невалидными данными и выводим его
        Microbe invalidMicrobe = new Microbe("", "E.coli", 500, -3.0);
        System.out.println("Invalid input microbe:");
        System.out.println("  " + invalidMicrobe);
        System.out.println();

        // 2. Создаем чашку Петри и добавляем 5+ микробов минимум 2 видов (один с твоим именем)
        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Sayat", "E.coli", 70, 1.0));        // Замени Alex на свое имя!
        dish.add(new Microbe("Boby", "E.coli", 85, 1.5));        // Быстро поделится
        dish.add(new Microbe("Goliath", "Bacillus", 60, 5.0));   // Большой размер = быстрый расход энергии
        dish.add(new Microbe("Tiny", "Bacillus", 45, 0.5));      // Экономный метаболизм
        dish.add(new Microbe("Alpha", "Salmonella", 65, 2.0));
        dish.add(invalidMicrobe);

        dish.printReport();
        System.out.println("--------------------------------------------------");

        // 3. Запускаем симуляцию на 8 тиков
        for (int t = 1; t <= 8; t++) {
            // Кормим первые 3 тика, чтобы вызвать деление, затем прекращаем, чтобы вызвать гибель
            if (t <= 3) {
                dish.feedAll(25);
            }

            int born = dish.tick();
            System.out.println("New daughters born this tick: " + born);
            dish.printReport();

            // Очищаем мертвых на 6-м тике (или можно делать это каждый тик)
            if (t == 6) {
                int removed = dish.removeDead();
                System.out.println(">> Cleaned up dead microbes: " + removed);
            }
            System.out.println("--------------------------------------------------");
        }

        // 4. Финальный отчет
        System.out.println("FINAL SUMMARY:");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}