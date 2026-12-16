public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("My Petri Dish", 20);

        Microbe m1 = new Microbe("Isa", "Amoeba", 100, 1.0);
        Microbe m2 = new Microbe("Tel", "Amoeba", 95, 1.0);
        Microbe m3 = new Microbe("Aviv", "Bags", 100, 0.5);
        Microbe m4 = new Microbe("Charli", "Bags", 1, 10.0);
        Microbe m5 = new Microbe("Xcx", "Amoeba", 70, 2.0);

        Microbe invalid = new Microbe("", "Bags", 500, -3);

        System.out.println("Invalid input example:");
        System.out.println(invalid);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        for (int i = 1; i <= 8; i++) {
            System.out.println("\n========== TICK " + i + " ==========");
            if (i == 3) {
                dish.feedAll(20);
                System.out.println("All microbes were fed.");
            }
            int daughters = dish.tick();
            System.out.println("Daughters added: " + daughters);
            dish.printReport();
            int removed = dish.removeDead();
            System.out.println("Dead microbes removed: " + removed);
        }

        System.out.println("\n========== FINAL REPORT ==========");

        System.out.println(dish);

        Microbe strongest = dish.strongest();

        if (strongest != null) {
            System.out.println("Strongest: " + strongest);
        } else {
            System.out.println("No living microbes.");
        }

        System.out.println("Avg energy: " + dish.averageEnergy());
    }
}