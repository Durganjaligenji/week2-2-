import java.util.Scanner;

public class ColorMeaningApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean keepRunning = true;

        System.out.println("=== Welcome to the Color Meaning App ===");

        while (keepRunning) {
            System.out.print("\nEnter a color name: ");
            String color = sc.nextLine().toLowerCase();

            switch (color) {
                case "red":
                    System.out.println("🔴 Red → Passion, Energy, Confidence");
                    break;
                case "blue":
                    System.out.println("🔵 Blue → Calmness, Trust, Intelligence");
                    break;
                case "green":
                    System.out.println("🟢 Green → Growth, Balance, Harmony");
                    break;
                case "yellow":
                    System.out.println("🟡 Yellow → Happiness, Optimism, Creativity");
                    break;
                case "black":
                    System.out.println("⚫ Black → Power, Mystery, Elegance");
                    break;
                case "white":
                    System.out.println("⚪ White → Purity, Simplicity, Peace");
                    break;
                default:
                    System.out.println("❓ Sorry, meaning for '" + color + "' is not in the list.");
            }

            System.out.print("\nDo you want to check another color? (yes/no): ");
            String answer = sc.nextLine().toLowerCase();
            if (answer.equals("no")) {
                keepRunning = false;
                System.out.println("Goodbye! Stay colorful 🌈");
            }
        }
        sc.close();
    }
}
