package org.example;

import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String s = "";
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<String>();



        while (!s.equals("3"))
        {
            System.out.println("Welcome to my Task manager");
            System.out.println("What would you like to do?");
            System.out.println("1: add task");
            System.out.println("2: show tasks");
            System.out.println("3: exit");

            s = scanner.nextLine();

            if (s.equals("1"))
            {
                System.out.println("What task would you like to add?");
                tasks.add(scanner.nextLine());
            }

            if (s.equals("2"))
            {
                for (String item : tasks)
                {
                    System.out.println(item);
                }
            }
        }
    }
}