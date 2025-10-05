//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Эдвард");
        BankAccount acc2 = new BankAccount("Степанита");

        System.out.println("=== Проверка генерации номеров счетов ===");
        System.out.println("Номер счета Эдварда: " + acc1.getNumber());
        System.out.println("Номер счета Степаниты: " + acc2.getNumber());


        System.out.println("\n=== Начальное состояние счетов ===");
        System.out.println(acc1);
        System.out.println(acc2);

        System.out.println("\n=== Операции ===");

        if (acc1.deposit(1000)) {
            System.out.println("Эдвард пополнил счет на 1000. Баланс: " + acc1.getBalance());
        } else {
            System.out.println("Не удалось пополнить счет Эдварда.");
        }

        if (acc1.withdraw(500)) {
            System.out.println("Эдвард снял 500. Баланс: " + acc1.getBalance());
        } else {
            System.out.println("Не удалось снять деньги у Эдварда.");
        }

        if (acc1.transfer(acc2, 300)) {
            System.out.println("Эдвард перевел 300 Степаните.");
            System.out.println("Баланс Эдварда: " + acc1.getBalance());
            System.out.println("Баланс Степаниты: " + acc2.getBalance());
        } else {
            System.out.println("Не удалось перевести деньги.");
        }

        if (acc1.withdraw(500)) {
            System.out.println("Эдвард снял 500. Баланс: " + acc1.getBalance());
        } else {
            System.out.println("Не удалось снять 500 у Эдварда (недостаточно средств).");
        }


        System.out.println("\n=== Проверки edge-case ===");

        boolean selfTransfer = acc1.transfer(acc1, 100);
        System.out.println("Перевод на самого себя: " + (selfTransfer ? "прошел" : "отклонен"));

        boolean nullTransfer = acc1.transfer(null, 100);
        System.out.println("Перевод на null: " + (nullTransfer ? "прошел" : "отклонен"));

        acc2.setBlocked(true);
        boolean blockedTransfer = acc1.transfer(acc2, 100);
        System.out.println("Перевод на заблокированный счет: " + (blockedTransfer ? "прошел" : "отклонен"));
        acc2.setBlocked(false);


        System.out.println("\n=== Итоговое состояние счетов ===");
        System.out.println(acc1);
        System.out.println(acc2);


        System.out.println("\n=== Проверка equals() ===");

        BankAccount acc3 = new BankAccount("Эдвард");
        BankAccount acc4 = new BankAccount("Эдвард"); // другой объект с тем же именем

        System.out.println("Номер счета acc3: " + acc3.getNumber());
        System.out.println("Номер счета acc4: " + acc4.getNumber());

        System.out.println("Сравнение acc1 с самим собой: " + acc1.equals(acc1)); // true
        System.out.println("Счет Эдвард (acc1) равен счету Эдвард (acc3)? " + acc1.equals(acc3)); // false
        System.out.println("Счет Эдвард (acc3) равен счету Эдвард (acc4)? " + acc3.equals(acc4)); // false, номера разные

        System.out.println("hashCode acc3 = " + acc3.hashCode());
        System.out.println("hashCode acc4 = " + acc4.hashCode());

    }
}