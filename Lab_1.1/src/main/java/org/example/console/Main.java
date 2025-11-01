package org.example.console;

import org.example.domain.BacteriaColony;
import org.example.domain.BacteriaComponent;
import org.example.domain.SingleBacteria;
import org.example.simulation.ColonyFacade;

import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ColonyFacade colonyFacade = new ColonyFacade("Main Colony");
        Map<String, BacteriaComponent> registry = new HashMap<>();

        System.out.println("=== Simulation of Bacteria Colony ===");
        System.out.println("""
                Commands:
                1 - Add bacterium
                2 - Create subcolony
                3 - Add member to subcolony
                4 - Reproduce all
                5 - Show status
                6 - Show reproduction history
                0 - Exit
                """);

        while (true) {
            System.out.print("Enter command: ");
            int cmd = readInt();

            switch (cmd) {
                case 1 -> addBacterium(registry, colonyFacade);
                case 2 -> createSubColony(registry);
                case 3 -> addToSubColony(registry);
                case 4 -> {
                    colonyFacade.reproduceAll();
                    System.out.println("Reproduction cycle complete.");
                }
                case 5 -> System.out.println(colonyFacade.getStatus());
                case 6 -> {
                    if (colonyFacade.getStatistics().isEmpty()) {
                        System.out.println("No history yet.");
                    } else {
                        for (String entry : colonyFacade.getStatistics().getHistory()) {
                            System.out.println(entry);
                        }
                    }
                }
                case 0 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Unknown command.");
            }
        }
    }

    private static void addBacterium(Map<String, BacteriaComponent> registry, ColonyFacade colonyFacade) {
        System.out.print("Enter bacterium name: ");
        String name = scanner.nextLine();
        System.out.print("Enter reproduction rate (e.g. 0.5): ");
        double rate = readDouble();
        SingleBacteria b = new SingleBacteria(name, rate);
        registry.put(name, b);
        colonyFacade.addBacterium(b);
        System.out.println("Created and added bacterium " + name);
    }

    private static void createSubColony(Map<String, BacteriaComponent> registry) {
        System.out.print("Enter subcolony name: ");
        String name = scanner.nextLine();
        BacteriaColony c = new BacteriaColony(name);
        registry.put(name, c);
        System.out.println("Created subcolony " + name);
    }

    private static void addToSubColony(Map<String, BacteriaComponent> registry) {
        System.out.print("Enter subcolony name: ");
        String colonyName = scanner.nextLine();
        BacteriaComponent colony = registry.get(colonyName);
        if (!(colony instanceof BacteriaColony)) {
            System.out.println("No such subcolony or it's not a colony.");
            return;
        }

        System.out.print("Enter member name to add: ");
        String memberName = scanner.nextLine();
        BacteriaComponent member = registry.get(memberName);
        if (member == null) {
            System.out.println("No such bacterium or subcolony.");
            return;
        }

        ((BacteriaColony) colony).add(member);
        System.out.println("Added " + memberName + " to " + colonyName);
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid decimal number: ");
            }
        }
    }
}
