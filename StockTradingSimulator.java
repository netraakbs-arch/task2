import java.util.ArrayList;
import java.util.Scanner;

class Stock {
    String symbol;
    double price;
    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
    void displayStock() {
        System.out.println(symbol + " - Price: $" + price);
    }
}
class Transaction {
        String type;
        String stockName;
        int quantity;
        double price;
        Transaction(String type, String stockName, int quantity, double price) {
            this.type = type;
            this.stockName = stockName;
            this.quantity = quantity;
            this.price = price;
        }
        void displayTransaction() {
            System.out.println(type + " " + quantity + " shares of " 
            + stockName + " at $" + price);
        }
}
class User {
    String name;
    double balance;
    ArrayList<Stock> portfolio = new ArrayList<>();
    ArrayList<Transaction> transactions = new ArrayList<>();
    User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }
    void buyStock(Stock stock, int quantity) {
        double cost = stock.price * quantity;
        if (cost <= balance) {
            balance -= cost;
            for (int i = 0; i < quantity; i++) {
                portfolio.add(stock);
            }
            transactions.add(
                new Transaction("Bought", stock.symbol, quantity, stock.price)
            );
            System.out.println("Stock purchased successfully!");
        } 
        else {
            System.out.println("Insufficient balance!");
        }
    }
    void sellStock(Stock stock, int quantity) {
        int count = 0;
        for (Stock s : portfolio) {
            if (s.symbol.equals(stock.symbol)) {
                count++;
            }
        }
        if (count >= quantity) {
            balance += stock.price * quantity;
            for (int i = 0; i < quantity; i++) {
                portfolio.remove(stock);
            }
            transactions.add(
                new Transaction("Sold", stock.symbol, quantity, stock.price)
            );
            System.out.println("Stock sold successfully!");
        }
        else {
            System.out.println("Not enough shares!");
        }
    }
    void showPortfolio() {
        double value = 0;
        System.out.println("\n--- Portfolio ---");
        for (Stock s : portfolio) {
            System.out.println(s.symbol);
            value += s.price;
        }
        System.out.println("Portfolio Value: $" + value);
        System.out.println("Cash Balance: $" + balance);
    }
    void showTransactions() {
        System.out.println("\n--- Transaction History ---");
        for (Transaction t : transactions) {
            t.displayTransaction();
        }
    }
}
public class StockTradingSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Stock> market = new ArrayList<>();
        market.add(new Stock("AAPL", 180));
        market.add(new Stock("GOOGL", 140));
        market.add(new Stock("TSLA", 250));
        User user = new User("Trader", 1000);
        int choice;
        do {
            System.out.println("\n===== STOCK TRADING SYSTEM =====");
            System.out.println("1. Display Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transactions");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch(choice) {
                case 1:
                    System.out.println("\n--- Market Data ---");
                    for (Stock s : market) {
                        s.displayStock();
                    }
                    break;
                case 2:
                    System.out.print("Enter stock symbol: ");
                    String buySymbol = sc.next();
                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();
                    for (Stock s : market) {
                        if (s.symbol.equals(buySymbol)) {
                            user.buyStock(s, buyQty);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter stock symbol: ");
                    String sellSymbol = sc.next();
                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();
                    for (Stock s : market) {
                        if (s.symbol.equals(sellSymbol)) {
                            user.sellStock(s, sellQty);
                        }
                    }break;
                case 4:
                    user.showPortfolio();
                    break;
                case 5:
                    user.showTransactions();
                    break;
                case 6:
                    System.out.println("Thank you for using Stock Trading Simulator!");
                    break;
                default:
                    System.out.println("Invalid choice!");
                }
            } 
            while(choice != 6);
            sc.close();
        }
}