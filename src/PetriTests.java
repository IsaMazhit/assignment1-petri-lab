public class PetriTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {

        System.out.println("===== MICROBES TESTS =====");

        Microbe m1 = new Microbe("Bob", "E.coli", 80, 1.0);

        check("Normal constructor", m1.getName().equals("Bob"));
        check("Normal energy", m1.getEnergy() == 80);
        check("Normal size", m1.getSize() == 1.0);
        check("Microbe is alive", m1.isAlive());

        Microbe m2 = new Microbe("Tom", "Bacteria", 0, 0.5);

        check("Energy 0 is valid", m2.getEnergy() == 0);
        check("Minimum size is valid", m2.getSize() == 0.5);

        m2.setSize(10.0);
        check("Maximum size is valid", m2.getSize() == 10.0);

        Microbe m3 = new Microbe("", null, 500, -3);

        check("Invalid name replaced", m3.getName().equals("microbe"));
        check("Invalid species replaced", m3.getSpecies().equals("unknown"));
        check("Invalid energy replaced", m3.getEnergy() == 50);
        check("Invalid size replaced", m3.getSize() == 1.0);

        check("Invalid setName rejected", !m1.setname(" "));
        check("Invalid setSize rejected", !m1.setSize(Double.NaN));

        m1.eat(50);
        check("Energy does not exceed 100", m1.getEnergy() == 100);

        check("Metabolism calculation", m1.metabolism() == 3);

        Microbe daughter = m1.divide();

        check("Microbe can divide", daughter != null);
        check("Daughter has generation 2",
                daughter != null && daughter.getGeneration() == 2);

        System.out.println("\n===== PETRI DISH TESTS =====");

        PetriDish dish = new PetriDish("Test Dish", 5);

        check("Dish constructor", dish.getLabel().equals("Test Dish"));
        check("Initial count is zero", dish.getCount() == 0);
        check("Dish capacity is 5", dish.getCapacity() == 5);

        check("Add microbe", dish.add(new Microbe("Alex", "E.coli")));
        check("Cannot add null", !dish.add(null));
        check("Get microbe", dish.get(0) != null);
        check("Invalid index returns null", dish.get(10) == null);

        dish.tick();

        check("Tick number increases", dish.getTickNumber() == 1);

        PetriDish invalidDish = new PetriDish("", 200);

        check("Invalid capacity replaced",
                invalidDish.getCapacity() == 10);

        System.out.println("\n===== TEST RESULTS =====");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }
}
