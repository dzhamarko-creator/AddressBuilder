import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        System.out.print("Full name: ");
        sb.append("Full Name: ").append(sc.nextLine()).append("\n\n");

        System.out.print("Billing Street: ");
        sb.append("Billing Address:\n").append(sc.nextLine()).append("\n");
        System.out.print("Billing City: ");
        sb.append(sc.nextLine()).append(", ");
        System.out.print("Billing State: ");
        sb.append(sc.nextLine()).append(" ");
        System.out.print("Billing Zip: ");
        sb.append(sc.nextLine()).append("\n\n");

        System.out.print("Shipping Street: ");
        sb.append("Shipping Address:\n").append(sc.nextLine()).append("\n");
        System.out.print("Shipping City: ");
        sb.append(sc.nextLine()).append(", ");
        System.out.print("Shipping State: ");
        sb.append(sc.nextLine()).append(" ");
        System.out.print("Shipping Zip: ");
        sb.append(sc.nextLine());

        System.out.println("\n--- Address Information ---");
        System.out.println(sb);
        sc.close();
    }
}
