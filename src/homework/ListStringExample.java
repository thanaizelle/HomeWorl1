package homework;

import java.util.ArrayList;
import java.util.Scanner;

public class ListStringExample {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Orange");
        fruits.add("Strawberry");

        System.out.println("Your favorite fruits:");
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println((i + 1) + " - " + fruits.get(i));
        }

        System.out.println("Choose a fruit by number:");
        int choice = sc.nextInt();

        if (choice >= 1 && choice <= fruits.size()) {
            System.out.println("You selected: " + fruits.get(choice - 1) + " ");
        } else {
            System.out.println("Invalid choice!");
        }
    }
}