import java.util.ArrayList;

public class Account {
    private String username;
    private String password;
    ArrayList<Portfolio> portfolios;

    public Account(String username, String password){
        this.password = password;
        this.username = username;
        // if password hashed found in database and username matches then fetch portfolios
        // set up api for accessing data
    }
}
