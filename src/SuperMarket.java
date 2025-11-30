public class SuperMarket {

    Product bread;
    Product fruit;
    Product toiletPaper;
    Product cheese;


    SuperMarket(Product bread, Product fruit, Product cheese,  Product toiletPaper) {
        this.bread = bread;
        this.fruit = fruit;
        this.toiletPaper = toiletPaper;
        this.cheese = cheese;
    }

    public void buyItem(Product product, int amount) {
        if (amount <= product.amount) {
            System.out.println("You bought " + amount + " " + product.name + " for " + product.price + " euro!");
        } else {
            System.out.println("You cannot buy " + amount + " " + product.name + ", we only have " + product.amount + " " + product.name + " in stock.");
        }
    }

    public void buyBread(int amount) {
        buyItem(this.bread, amount);
    }

    public void buyFruit(int amount) {
        buyItem(this.fruit, amount);
    }

    public void buyCheese(int amount) {
        buyItem(this.cheese, amount);
    }

    public void buyToiletPaper(int amount) {
        buyItem(this.toiletPaper, amount);
    }
}
