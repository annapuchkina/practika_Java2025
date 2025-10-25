//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.function.Predicate;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        demoPrintable();
        demoNullEmptyChecks();
        demoStringCheck();
        demoHeavyBox();
        demoNumberFunction();
        demoRandomSupplier();
        demoDeprecatedEx();
        demoJsonField();
    }

    // 1.1
    static void demoPrintable() {
        System.out.println("- 1.1");

        Printable message = () -> System.out.println("Я лямбда я лямбда!");
        message.print();

        runPrint(() -> System.out.println("Лямбда, переданная в метод runPrint"));
    }
    static void runPrint(Printable p) {
        p.print();
    }

    // 1.2
    static void demoNullEmptyChecks() {
        System.out.println("\n- 1.2");

        Predicate<String> notNull = str -> str != null;

        Predicate<String> notEmpty = str -> str != null && !str.isEmpty();

        Predicate<String> notNullAndNotEmpty = notNull.and(s -> !s.isEmpty());

        String s1 = null;
        String s2 = "";
        String s3 = "hihi";

        System.out.println("исходные значения:");
        System.out.println("s1: " + s1);
        System.out.println("s2: " + s2);
        System.out.println("s3: " + s3);

        System.out.println("\nне null:");
        System.out.println("s1: " + notNull.test(s1));
        System.out.println("s2: " + notNull.test(s2));
        System.out.println("s3: " + notNull.test(s3));

        System.out.println("\nне пустое занчение:");
        try{
            System.out.println("s1: " + notEmpty.test(s1));
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println("s2: " + notEmpty.test(s2));
        System.out.println("s3: " + notEmpty.test(s3));

        System.out.println("\nне null и не пустое значение:");
        System.out.println("s1: " + notNullAndNotEmpty.test(s1));
        System.out.println("s2: " + notNullAndNotEmpty.test(s2));
        System.out.println("s3: " + notNullAndNotEmpty.test(s3));
    }

    // 1.3
    static void demoStringCheck() {
        System.out.println("\n- 1.3");

        String t1 = "Edvard";
        String t2 = "Jack";
        String t3 = "Jia";
        String t4 = "Nina";
        String t5 = null;

        System.out.println("t1 (Edvard): " + checkString(t1));
        System.out.println("t2 (Jack): " + checkString(t2));
        System.out.println("t3 (Jia): " + checkString(t3));
        System.out.println("t4 (Nina): " + checkString(t4));
        System.out.println("t5 (null): " + checkString(t5));
    }
    static boolean checkString(String str) {
        if (str == null || str.isEmpty()) return false;
        String s = str.toUpperCase(Locale.ROOT);

        Predicate<String> startsWithJorN = x -> x.startsWith("J") || x.startsWith("N");
        Predicate<String> endsWithA      = x -> x.endsWith("A");

        return startsWithJorN.and(endsWithA).test(s);
    }

    // 1.4*
    static void demoHeavyBox() {
        System.out.println("\n- 1.4*");

        HeavyBox box1 = new HeavyBox(15);
        HeavyBox box2 = new HeavyBox(30);

        Consumer<HeavyBox> send = b -> System.out.println("Отгрузили ящик с весом " + b.getWeight());
        Consumer<HeavyBox> deliver = b -> System.out.println("Отправляем ящик с весом " + b.getWeight());

        Consumer<HeavyBox> processBox = send.andThen(deliver);

        processBox.accept(box1);
        processBox.accept(box2);
    }

    // 1.5*
    static void demoNumberFunction() {
        System.out.println("\n- 1.5*");

        Function<Integer, String> checkNumber = n -> {
            if (n > 0) return "Положительное число";
            else if (n < 0) return "Отрицательное число";
            else return "Ноль";
        };

        int[] numbers = {10, -5, 0};

        for (int n : numbers) {
            System.out.println(n + " - " + checkNumber.apply(n));
        }
    }

    // 1.6*
    static void demoRandomSupplier() {
        System.out.println("\n- 1.6");

        Random random = new Random();

        Supplier<Integer> randomNumber = () -> random.nextInt(11);

        System.out.println("рандомные числа:");
        for (int i = 0; i < 5; i++) {
            System.out.println(randomNumber.get());
        }
    }

    // 2.1
    static void demoDeprecatedEx() {
        System.out.println("\n- 2.1");
        DeprecatedExProcessor.process(OldClass.class);
        DeprecatedExProcessor.process(PartiallyOldClass.class);
    }

    // 2.2*
    static void demoJsonField() {
        System.out.println("\n- 2.2*");

        UserProfile user = new UserProfile(
                "Ингиборга Дапкунайте",
                39,
                "inga@example.com",
                "pass123"
        );

        String json = JsonSerializer.toJson(user);
        System.out.println(json);
    }
}