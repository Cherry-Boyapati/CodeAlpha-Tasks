import java.util.*;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Portfolio {
    HashMap<String, Integer> holdings = new HashMap<>();

    public void buy(String stockName, int quantity) {
        holdings.put(stockName, holdings.getOrDefault(stockName, 0) + quantity);
    }

    public boolean sell(String stockName, int quantity) {
        if (!holdings.containsKey(stockName)) {
            return false;
        }

        int current = holdings.get(stockName);

        if (current < quantity) {
            return false;
        }

        holdings.put(stockName, current - quantity);

        if (holdings.get(stockName) == 0) {
            holdings.remove(stockName);
        }

        return true;
    }

    public void displayPortfolio() {
        System.out.println("\n===== YOUR PORTFOLIO =====");

        if (holdings.isEmpty()) {
            System.out.println("No stocks purchased.");
            return;
        }

        for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue() + " Shares");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> market = new ArrayList<>();

        market.add(new Stock("Apple", 180));
        market.add(new Stock("Google", 150));
        market.add(new Stock("Microsoft", 120));
        market.add(new Stock("Tesla", 250));

        Portfolio portfolio = new Portfolio();

        double balance = 10000;

        while (true) {

            System.out.println("\n==================================");
            System.out.println("     STOCK TRADING PLATFORM");
            System.out.println("==================================");

            System.out.println("Balance : $" + balance);

            System.out.println("\n1. Display Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nAvailable Stocks");

                    for (int i = 0; i < market.size(); i++) {
                        Stock s = market.get(i);
                        System.out.println((i + 1) + ". " + s.name + " - $" + s.price);
                    }

                    break;

                case 2:

                    System.out.println("\nChoose Stock");

                    for (int i = 0; i < market.size(); i++) {
                        Stock s = market.get(i);
                        System.out.println((i + 1) + ". " + s.name + " - $" + s.price);
                    }

                    System.out.print("Enter Stock Number : ");
                    int stockNo = sc.nextInt();

                    if (stockNo < 1 || stockNo > market.size()) {
                        System.out.println("Invalid Stock.");
                        break;
                    }

                    System.out.print("Enter Quantity : ");
                    int qty = sc.nextInt();

                    Stock selected = market.get(stockNo - 1);

                    double totalCost = selected.price * qty;

                    if (totalCost > balance) {
                        System.out.println("Insufficient Balance.");
                    } else {
                        balance -= totalCost;
                        portfolio.buy(selected.name, qty);
                        System.out.println("Stock Purchased Successfully.");
                    }

                    break;

                case 3:

                    portfolio.displayPortfolio();

                    System.out.print("\nEnter Stock Name : ");
                    String stockName = sc.next();

                    System.out.print("Enter Quantity : ");
                    int sellQty = sc.nextInt();

                    boolean found = false;

                    for (Stock s : market) {

                        if (s.name.equalsIgnoreCase(stockName)) {

                            found = true;

                            if (portfolio.sell(s.name, sellQty)) {

                                balance += s.price * sellQty;

                                System.out.println("Stock Sold Successfully.");

                            } else {

                                System.out.println("Not enough shares.");

                            }
                        }
                    }

                    if (!found) {
                        System.out.println("Stock not found.");
                    }

                    break;

                case 4:

                    portfolio.displayPortfolio();
                    System.out.println("\nAvailable Balance : $" + balance);

                    break;

                case 5:

                    System.out.println("\nThank you for using the Stock Trading Platform!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}