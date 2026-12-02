
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String type;
    private double amount;
    private LocalDateTime dateTime;

    public Transaction(String type, double amount) {

        this.type = type;
        this.amount = amount;
        this.dateTime = LocalDateTime.now();
    }

    public Transaction(String type, double amount, String dateTime) {

        this.type = type;
        this.amount = amount;
        this.dateTime = LocalDateTime.parse(dateTime);
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getFormattedDate() {

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a");

        return dateTime.format(formatter);
    }
}

