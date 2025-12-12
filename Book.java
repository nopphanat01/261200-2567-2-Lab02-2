public class Book {
    String title;
    String author;
    double price;
    public Book() {
        this("One piece", "Oda", 1000.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }


    public void updatePrice(double newPrice) {
        if (newPrice < 0) {
            System.out.println("Error: Price cannot be negative!");
        } else {
            this.price = newPrice;
        }
    }

    public void applyDiscount(double discountPercentage) {
        if (discountPercentage > 0.0 && discountPercentage < 100.0) {
            double discountAmount = this.price * (discountPercentage / 100.0);
            this.price = this.price - discountAmount;
            System.out.println("Discount applied: " + discountPercentage + "%. New price: " + this.price);

        } else {
            System.out.println("Error: Invalid discount percentage. (" + discountPercentage + "%)");
        }
    }


}