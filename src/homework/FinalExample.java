package homework;

import java.util.Scanner;

public class FinalExample {

    static final String PLANET1 = "Earth";
    static final String PLANET2 = "Mars";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose your planet to visit: 1 Earth, 2 Mars");
        int choice = sc.nextInt();

        if (choice == 1) {
            visitPlanet(PLANET1);
        } else if (choice == 2) {
            visitPlanet(PLANET2);
        } else {
            System.out.println("No such planet!");
        }

        // ❌ PLANET1 = "Venus"; // Ошибка! Final нельзя менять
    }

    static void visitPlanet(final String planet) {
        System.out.println("You are visiting: " + planet);
        System.out.println("Enjoy your trip! ");
    }
}