package Praktika;

public class Bank {
    int id = 2308;
    String name = "Антон";
    String surname = "Алексеев";
    double balance = 200000;
    String department = "Java Developer";

    void Popolnenie(double SummaPopolnenya) {
        System.out.println("Данные клиента: " + "\nИмя: " + name + " " +
                "\nФамилия: " + surname + "\nID: " + id +
                "\nДолжность: " + " " + department);
        System.out.println("Сумма на счету: " + balance + " Руб");
        System.out.println("Сумма увеличилась на: " + SummaPopolnenya + " Руб");
        balance += SummaPopolnenya;
        System.out.println("Итоговая сумма: " + balance + " Руб");
        System.out.println();
    }

}

class BankTest {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.Popolnenie(50000);
    }
}




