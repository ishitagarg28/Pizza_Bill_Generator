package PizzaBill;

public class Main {
    public static void main(String[] args) {
        Pizza basePizza = new Pizza(true);
        // basePizza.getPizzaPrice();
        basePizza.addExtraToppings();
        basePizza.addExtraCheese();
        basePizza.takeAway();
        basePizza.takeAway();
        basePizza.addExtraCheese();
        basePizza.getBill();
        basePizza.generateHtmlBill();
        // DeluxPizza dp = new DeluxPizza(true);
        // dp.addExtraCheese();
        // dp.addExtraToppings();
        // dp.takeAway();
        // dp.getBill();
        // dp.generateHtmlBill();
    }
}
