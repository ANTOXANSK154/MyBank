package Praktika;

import java.util.Scanner;

public class MyBank {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Создаем двух клиентов
        MyBank1 client1 = new MyBank1();
        client1.id = 2308;
        client1.name = "Антон";
        client1.surname = "Алексеев";
        client1.balance = 200000;
        client1.department = "Монтажник";

        MyBank1 client2 = new MyBank1();
        client2.id = 2309;
        client2.name = "Марина";
        client2.surname = "Алексеева";
        client2.balance = 150000;
        client2.department = "Методист";

        MyBank1 client3 = new MyBank1();
        client3.id = 2310;
        client3.name = "Алиса";
        client3.surname = "Алексеева";
        client3.balance = 1500;
        client3.department = "Школьница";

        System.out.print("Введите ID клиента: ");
        int inputId = scanner.nextInt();

        // Проверяем введенный ID и выводим информацию
        if (inputId == client1.id) {
            printClientInfo(client1);
        } else if (inputId == client2.id) {
            printClientInfo(client2);
        }else if (inputId == client3.id) {
            printClientInfo(client3);
        } else {
            System.out.println("Клиент с ID " + inputId + " не найден!");
        }

        scanner.close();
    }

    // Метод для вывода информации о клиенте
    public static void printClientInfo(MyBank1 client) {
        System.out.println("=== Информация о клиенте ===");
        System.out.println("ID: " + client.id);
        System.out.println("Имя: " + client.name);
        System.out.println("Фамилия: " + client.surname);
        System.out.println("Баланс: " + client.balance + " руб.");
        System.out.println("Отдел: " + client.department);
    }
}

class MyBank1 {
    int id;
    String name;
    String surname;
    double balance;
    String department;
}