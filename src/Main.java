import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Product p1 = new Product("bread", 2, 3);
        Product p2 = new Product("fruit", 4, 3);
        Product p3 = new Product("cheese", 5, 2);
        Product p4 = new Product("toiletpaper", 1, 2);

        SuperMarket supermarket = new SuperMarket(p1,p2,p3,p4);
        Customer customer = new Customer("Customer");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Which product do you want to buy?");
        String productName = scanner.nextLine();

        System.out.println("How many do you want to buy?");
        int amount = scanner.nextInt();

        customer.goToSuperMarket(supermarket);
        customer.buyItem(productName, amount);

    }
}
