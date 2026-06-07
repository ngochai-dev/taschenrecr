import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== EINFACHER TASCHENRECHNER ===");
            System.out.println("1. Addieren");
            System.out.println("2. Subtrahieren");
            System.out.println("3. Multiplizieren");
            System.out.println("4. Dividieren");
            System.out.println("5. Beenden");
            System.out.print("Bitte wählen: ");

            int choice = sc.nextInt();

            if (choice == 5) {
                System.out.println("Programm beendet. Auf Wiedersehen!");
                break;
            }

            System.out.print("Erste Zahl eingeben: ");
            double a = sc.nextDouble();

            System.out.print("Zweite Zahl eingeben: ");
            double b = sc.nextDouble();

            double result = 0;

            switch (choice) {
                case 1:
                    result = a + b;
                    break;
                case 2:
                    result = a - b;
                    break;
                case 3:
                    result = a * b;
                    break;
                case 4:
                    if (b == 0) {
                        System.out.println("❌ Fehler: Division durch 0 ist nicht möglich.");
                        continue;
                    }
                    result = a / b;
                    break;
                default:
                    System.out.println("❌ Ungültige Auswahl.");
                    continue;
            }

            System.out.println("➡ Ergebnis: " + result);
        }
    }
}
