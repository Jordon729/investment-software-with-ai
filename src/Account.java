import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.generators.Argon2BytesGenerator;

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
    public Account(){
        Scanner scanner = new Scanner(System.in);  // Create a Scanner object
        System.out.println("Enter username");
        this.username = scanner.next();
        System.out.println("Enter password");
        this.password = scanner.next();

    }
    public byte[][] hash(String password){
        byte[] salt = generateSalt16Byte();
        Argon2Parameters.Builder builder = new Argon2Parameters.Builder(Argon2Parameters.ARGON2_id)
                .withVersion(Argon2Parameters.ARGON2_VERSION_13)
                .withIterations(2)
                .withMemoryAsKB(66536)
                .withParallelism(1)
                .withSalt(salt);
        Argon2BytesGenerator generate = new Argon2BytesGenerator();
        generate.init(builder.build());
        byte[] result = new byte[32];
        int x = generate.generateBytes(password.getBytes(StandardCharsets.UTF_8), result, 0, result.length);
        return new byte[][]{result, salt};
    }
    public byte[] generateSalt16Byte() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] salt = new byte[16];
        secureRandom.nextBytes(salt);
        return salt;
    }
}
