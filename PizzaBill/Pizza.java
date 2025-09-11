package PizzaBill;

import java.io.FileWriter;
import java.io.IOException;

public class Pizza {
    private int price;
    private Boolean veg;
    private int extraCheesePrice = 100;
    private int extraToppingsPrice = 150;
    private int backPackPrice = 20;
    private int basePizzaPrice;
    private boolean isExtraCheeseAdded = false;
    private boolean isExtraToppingsAdded = false;
    private boolean isOptedTakeAway = false;

    public Pizza(Boolean veg) {
        this.veg = veg;
        if (this.veg) {
            this.price = 300;
        } else {
            this.price = 400;
        }
        basePizzaPrice = this.price;
    }

    // public void getPizzaPrice() {
    // System.out.println(this.price);
    // }
    public void addExtraCheese() {
        isExtraCheeseAdded = true;
        // System.out.println("Extra cheese Added");
        this.price += extraCheesePrice;
    }

    public void addExtraToppings() {
        isExtraToppingsAdded = true;
        // System.out.println("Extra Toppings Added");
        this.price += extraToppingsPrice;
    }

    public void takeAway() {
        isOptedTakeAway = true;
        // System.out.println("Take away opted");
        this.price += backPackPrice;
    }

    public void getBill() {
        // System.out.println(this.price);
        String bill = "";
        System.out.println("Pizza: " + basePizzaPrice);
        if (isExtraCheeseAdded) {
            bill += "Extra Cheese:" + extraCheesePrice + "\n";
        }
        if (isExtraToppingsAdded) {
            bill += "Extra Toppings Added:" + extraToppingsPrice + "\n";
        }
        if (isOptedTakeAway) {
            bill += "Take Away:" + backPackPrice + "\n";
        }
        bill += "Bill: " + this.price + "\n";
        System.out.println(bill);
    }

    public void generateHtmlBill() {
        try {
            FileWriter fw = new FileWriter("bill.html");
            fw.write("<!DOCTYPE html>");
            fw.write("<html lang='en'><head><meta charset='UTF-8'><title>Pizza Bill</title>");
            fw.write(
                    "<link href='https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap' rel='stylesheet'>");
            fw.write("<style>");
            fw.write(
                    "body { font-family: 'Roboto', sans-serif; margin:0; padding:0; display:flex; justify-content:center; align-items:center; height:100vh; background: linear-gradient(to right, #f5af19, #f12711); }");
            fw.write(
                    ".bill-container { background: rgba(255, 255, 255, 0.95); padding: 40px; border-radius: 20px; box-shadow: 0 10px 40px rgba(0,0,0,0.3); width: 450px; text-align:center; }");
            fw.write("h1 { color: #d62828; font-size: 32px; margin-bottom: 20px; text-shadow: 1px 1px 2px #fff; }");
            fw.write("table { width: 100%; border-collapse: collapse; margin-bottom: 20px; }");
            fw.write("th, td { padding: 14px; text-align: left; border-bottom: 1px solid #ddd; font-size: 16px; }");
            fw.write("tr:hover { background-color: #ffe5e0; transition: 0.3s; }");
            fw.write("th { background: linear-gradient(45deg, #ff416c, #ff4b2b); color: white; font-size: 18px; }");
            fw.write(
                    ".total { font-weight: bold; font-size: 22px; background: linear-gradient(90deg, #11998e, #38ef7d); color: white; }");
            fw.write("p { font-size: 14px; color: #333; margin-top: 10px; }");
            fw.write(".item-icon { margin-right: 8px; }");
            fw.write("</style></head><body>");
            fw.write("<div class='bill-container'>");
            fw.write("<h1>🍕 Your Pizza Bill</h1>");
            fw.write("<table>");
            fw.write("<tr><th>Item</th><th>Price</th></tr>");
            fw.write("<tr><td>🍕 Base Pizza</td><td>₹" + basePizzaPrice + "</td></tr>");
            if (isExtraCheeseAdded)
                fw.write("<tr><td>🧀 Extra Cheese</td><td>₹" + extraCheesePrice + "</td></tr>");
            if (isExtraToppingsAdded)
                fw.write("<tr><td>🍖 Extra Toppings</td><td>₹" + extraToppingsPrice + "</td></tr>");
            if (isOptedTakeAway)
                fw.write("<tr><td>🛍️ Take Away</td><td>₹" + backPackPrice + "</td></tr>");
            fw.write("<tr class='total'><td>Total</td><td>₹" + this.price + "</td></tr>");
            fw.write("</table>");
            fw.write("<p>🍴 Enjoy your meal!<br>❤️ Thank you for choosing " +
                    "<span style='background: linear-gradient(90deg, #ff416c, #ff4b2b); " +
                    "-webkit-background-clip: text; color: transparent; font-weight: bold; font-size: 20px;'>Ishita's PizzaHub</span></p>");
            fw.write("</div>");
            fw.write("</body></html>");
            fw.close();
            System.out.println("✅ Stylish HTML Bill generated → Open bill.html in your browser.");
        } catch (IOException e) {
            System.out.println("❌ Error while generating bill: " + e.getMessage());
        }
    }

}
/*
 * BasePizza:300
 * Toppings:150
 * Cheese:100
 * Take Away:20
 * 
 */