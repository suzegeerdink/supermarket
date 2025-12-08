public class Customer {
    String name;
    SuperMarket superMarket;

    Customer(String name) {
        this.name = name;
    }

    public void goToSuperMarket(SuperMarket superMarket) {
        this.superMarket = superMarket;
    }

    public void buyItem (String productName, int amount) {
        if (productName.equalsIgnoreCase("bread")) {
            superMarket.buyBread(amount);
        } else if (productName.equalsIgnoreCase("cheese")) {
            superMarket.buyCheese(amount);
        } else if (productName.equalsIgnoreCase("toiletpaper")) {
            superMarket.buyToiletPaper(amount);
        } else if (productName.equalsIgnoreCase("fruit")) {
            superMarket.buyFruit(amount);
        } else {
            System.out.println("Invalid product name");
        }
    }

}
