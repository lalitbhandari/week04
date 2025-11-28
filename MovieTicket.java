import java.util.Scanner;

public class MovieTicket {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String ageGroup, language;
        double price = 0;
        boolean isStudent, isFestival;

        // Inputs
        System.out.print("Enter age group (child/adult/senior): ");
        ageGroup = sc.next().toLowerCase();

        System.out.print("Enter movie language (nepali/hindi/english): ");
        language = sc.next().toLowerCase();

        System.out.print("Do you have a student ID? (true/false): ");
        isStudent = sc.nextBoolean();

        System.out.print("Is today festival day? (true/false): ");
        isFestival = sc.nextBoolean();

        // Base price by age group
        switch (ageGroup) {
            case "child":
                price = 150;
                break;
            case "adult":
                price = 250;
                break;
            case "senior":
                price = 200;
                break;
            default:
                System.out.println("Invalid age group!");
                return;
        }

        // Surcharge based on movie language
        switch (language) {
            case "hindi":
                price += 50;
                break;
            case "english":
                price += 100;
                break;
            case "nepali":
                // no extra charge
                break;
            default:
                System.out.println("Invalid language!");
                return;
        }

        // Student Discount 20%
        if (isStudent) {
            price = price - (price * 0.20);
        }

        // Festival Discount 15%
        if (isFestival) {
            price = price - (price * 0.15);
        }

        // Final Output
        System.out.println("Final Ticket Price: Rs. " + price);
    }
}
