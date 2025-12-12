package Praktika;

import java.util.Scanner;

public class CablePlus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int min = 1;
        int max = 100000;

        System.out.print("Укажите нужную длину кабеля: ");


        double length = scanner.nextDouble();
        System.out.println("Длина увеличиться на 2% : " + " ↴");
        length *= 1.02;

        System.out.println();

        System.out.println("Итоговая длина составляет: " + length + " метров...");

        scanner.close();
    }

}
