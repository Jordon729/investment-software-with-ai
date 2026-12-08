import java.time.LocalDateTime;

public class Transaction {
    private final LocalDateTime date;
    private final double price;
    private final String content;

    public Transaction(LocalDateTime date, double price, String content){
        this.date = date;
        this.price = price;
        this.content = content;
    }

    public LocalDateTime getDate() {
        return date;
    }
    public double getPrice(){
        return price;
    }
    public String getContent(){
        return content;
    }
}
