public class Main {
    public static void main(String[] args) {
        Product node = new Product(0001,"нода",126,"электротовары");
        Product radio = new Product(0002,"радио",100,"электротовары");
        Product book = new Product(0003,"книга",200,"литература");
        Product radio2 = new Product(0002,"радио",110,"электротовары");

        System.out.println(node);

        System.out.println(node.equals(radio));
        System.out.println(book.equals(radio));
        System.out.println(radio.equals(radio2));

        Product[] productsBasket1 = {node, radio};
        Product[] productsBasket2 = {radio, node};
        Product[] productsBasket3 = {node, radio};

        Order order1= new Order("Customer 1",productsBasket1);
        Order order2= new Order("Customer 2",productsBasket2);
        Order order3= new Order("Customer 1",productsBasket3);

        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);
        System.out.println("order1 = order2 = "+ order1.equals(order2));
        System.out.println("order1 = order3 = "+ order1.equals(order3));
    }
}
