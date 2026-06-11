import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double total = 0;
        int count = 5;

        System.out.println(count + " fənnin qiymətini daxil edin:");
        for (int i = 1; i <= count; i++) {
            System.out.print("Fənn " + i + ": ");
            total += scanner.nextDouble();
        }

        double average = total / count;
        System.out.printf("Ortalama: %.2f%n", average);

        if (average >= 91) System.out.println("Qiymət: A");
        else if (average >= 81) System.out.println("Qiymət: B");
        else if (average >= 71) System.out.println("Qiymət: C");
        else if (average >= 61) System.out.println("Qiymət: D");
        else System.out.println("Qiymət: F — Uğursuz");
    }
}
//branch changed