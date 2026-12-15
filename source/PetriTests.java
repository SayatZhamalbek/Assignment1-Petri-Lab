public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // --- NORMAL CASES (Обычные сценарии) ---
        Microbe m1 = new Microbe("Bob", "E.coli", 90, 2.0);
        check("normal: metabolism calculation (ceil(2.0 * 3) == 6)", m1.metabolism() == 6);

        Microbe daughter = m1.divide();
        check("normal: division splits energy and creates g2",
                daughter != null
                        && m1.getEnergy() == 45
                        && daughter.getEnergy() == 45
                        && daughter.getGeneration() == 2
                        && daughter.getName().equals("Bob-g2"));

        PetriDish dish = new PetriDish("Lab1", 5);
        dish.add(new Microbe("A", "S1", 20, 1.0));
        dish.add(new Microbe("B", "S1", 3, 1.0)); // Умрет после 1 тика (3 - 3 = 0)
        dish.add(new Microbe("C", "S1", 50, 1.0));
        dish.tick();
        int removed = dish.removeDead();
        check("normal: removeDead removes dead and shifts array without gaps",
                removed == 1 && dish.getCount() == 2 && dish.get(1).getName().equals("C"));

        // --- BOUNDARY CASES (Граничные значения) ---
        Microbe zeroEnergy = new Microbe("Zero", "E.coli", 0, 0.5);
        check("boundary: energy 0 is valid and microbe stays alive until first live()",
                zeroEnergy.getEnergy() == 0 && zeroEnergy.isAlive());

        Microbe exactDivide = new Microbe("Edge80", "E.coli", 80, 10.0);
        check("boundary: energy 80 allows division and size 10.0 is valid",
                exactDivide.canDivide() && exactDivide.getSize() == 10.0);

        Microbe oddDivide = new Microbe("Odd81", "E.coli", 81, 1.5);
        Microbe oddDaughter = oddDivide.divide();
        check("boundary: odd energy 81 splits into 40 and 40 (integer division)",
                oddDivide.getEnergy() == 40 && oddDaughter != null && oddDaughter.getEnergy() == 40);

        Microbe capEat = new Microbe("Hungry", "E.coli", 90, 1.0);
        capEat.eat(Integer.MAX_VALUE); // Проверка защиты от переполнения int
        check("boundary: eat caps energy at 100 without int overflow", capEat.getEnergy() == 100);

        // --- INVALID CASES (Некорректные данные) ---
        Microbe invalid = new Microbe("   ", null, -10, Double.NaN);
        check("invalid: blank name, null species, negative energy, and NaN size use defaults",
                invalid.getName().equals("microbe")
                        && invalid.getSpecies().equals("unknown")
                        && invalid.getEnergy() == 50
                        && invalid.getSize() == 1.0);

        check("invalid: setName rejects blank and setSize rejects NaN/out-of-range",
                !invalid.setName("  ") && !invalid.setSize(Double.NaN) && !invalid.setSize(10.1));

        PetriDish invalidDish = new PetriDish("", 0);
        check("invalid: blank dish label and 0 capacity default to 'dish' and 10",
                invalidDish.getLabel().equals("dish") && invalidDish.getCapacity() == 10);

        Microbe dead = new Microbe("Dead", "E.coli", 2, 1.0);
        dead.live(); // Умирает (2 - 3 <= 0)
        check("invalid: dead microbe cannot eat", !dead.eat(50) && dead.getEnergy() == 0);

        PetriDish fullDish = new PetriDish("Small", 1);
        fullDish.add(new Microbe("First", "E.coli", 90, 1.0));
        int bornInFull = fullDish.tick(); // 90 - 3 = 87 -> делится, но места в чашке нет
        check("invalid: daughter is lost when dish is full, parent still halves energy",
                bornInFull == 0 && fullDish.getCount() == 1 && fullDish.get(0).getEnergy() == 43);

        System.out.println("\nResults: " + passed + " passed, " + failed + " failed.");
    }
}