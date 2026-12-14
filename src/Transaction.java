import java.time.LocalDateTime;

public class Transaction {
    private final LocalDateTime date;
    private final double price;
    private final String name;
    private final String type;
    private final int quantity;


    public Transaction(LocalDateTime date, double price, int quantity, String type, String name){
        this.date = date;
        this.price = price;
        this.type = type;
        this.name = name;
        this.quantity = quantity;
    }

    public LocalDateTime getDate() {
        return date;
    }
    public double getPrice(){
        return price;
    }
    public String getType(){
        return type;
    }
    public int getQuantity(){
        return quantity;
    }
    public String getName(){
        return name;
    }
}
