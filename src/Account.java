public class Account {
    String username;
    String password;
    Portfolio[] portfolios;

    public Account(String username, String password){
        this.password = password;
        this.username = username;
        // if password hashed found in database and username matches then fetch portfolios
        // set up api for accessing data
    }
}
