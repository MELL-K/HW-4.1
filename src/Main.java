import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        Product telephon = new Product(1, "Nokia 3310", 4000, "Телефон");
        Product smartphon = new Product(2, "Samsung S23", 25000, "Смартфон");
        Product smartphon1 = new Product(3, "iPhone 4s", 14000, "Смартфон");

        System.out.println(telephon);
        System.out.println(telephon.equals(smartphon));
        System.out.println(smartphon1.equals(smartphon));
        System.out.println(Objects.equals(telephon, smartphon));


        Product[] productBasket1 = {telephon, smartphon};
        Product[] productBasket2 = {telephon, smartphon1};

        Order order = new Order("Nokia", productBasket1);
        Order order1 = new Order("Apple", productBasket2);

        System.out.println((order));
        System.out.println(order.equals(order1));
        System.out.println(order1.equals(order));
    }
}