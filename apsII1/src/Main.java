public class Main {
    public static void main(String[] args) {
        PizzaStore nyStore = new NYStylePizzaStore();

        System.out.println("Ethan ordered a " + "queijo");
        Pizza pizza = nyStore.orderPizza("queijo");
        System.out.println(pizza);
        System.out.println();

        System.out.println("Joel ordered a " + "mariscos");
        pizza = nyStore.orderPizza("mariscos");
        System.out.println(pizza);
        System.out.println();

        System.out.println("Sarah ordered a " + "vegetariana");
        pizza = nyStore.orderPizza("vegetariana");
        System.out.println(pizza);
        System.out.println();

        System.out.println("Mike ordered a " + "calabresa");
        pizza = nyStore.orderPizza("calabresa");
        System.out.println(pizza);
    }
}