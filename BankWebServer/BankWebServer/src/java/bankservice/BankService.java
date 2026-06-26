package bankservice;

import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import java.util.HashMap;
import java.util.Map;

@WebService(serviceName = "BankService")
public class BankService {

    // ===== User Model =====
    static class User {
        String password;
        double balance;

        User(String password, double balance) {
            this.password = password;
            this.balance = balance;
        }
    }

    // ===== Users Storage =====
    static Map<String, User> users = new HashMap<>();

    // ===== Constructor =====
    public BankService() {
        users.put("Abdelrhman", new User("20223940", 10000));
        users.put("Mohamed", new User("20224655", 50000));
    }

    // ===== LOGIN =====
    @WebMethod
    public boolean login(
            @WebParam(name = "username") String username,
            @WebParam(name = "password") String password) {

        return users.containsKey(username)
                && users.get(username).password.equals(password);
    }

    // ===== GET BALANCE =====
    @WebMethod
    public double getBalance(
            @WebParam(name = "username") String username) {

        if (!users.containsKey(username)) {
            return -1; // user not found
        }

        return users.get(username).balance;
    }

    // ===== DEPOSIT =====
    @WebMethod
    public String deposit(
            @WebParam(name = "username") String username,
            @WebParam(name = "amount") double amount) {

        if (!users.containsKey(username)) {
            return "User not found";
        }

        if (amount <= 0) {
            return "Amount must be positive";
        }

        User u = users.get(username);
        u.balance += amount;

        return "Deposit successful. Balance = " + u.balance;
    }

    // ===== WITHDRAW =====
    @WebMethod
    public String withdraw(
            @WebParam(name = "username") String username,
            @WebParam(name = "amount") double amount) {

        if (!users.containsKey(username)) {
            return "User not found";
        }

        if (amount <= 0) {
            return "Amount must be positive";
        }

        User u = users.get(username);

        if (u.balance < amount) {
            return "Not enough balance";
        }

        u.balance -= amount;
        return "Withdraw successful. Balance = " + u.balance;
    }

    // ===== TRANSFER =====
    @WebMethod
    public String transfer(
            @WebParam(name = "fromUser") String fromUser,
            @WebParam(name = "toUser") String toUser,
            @WebParam(name = "amount") double amount) {

        if (!users.containsKey(fromUser)) {
            return "Sender not found";
        }

        if (!users.containsKey(toUser)) {
            return "Target user not found";
        }

        if (amount <= 0) {
            return "Amount must be positive";
        }

        User sender = users.get(fromUser);
        User receiver = users.get(toUser);

        if (sender.balance < amount) {
            return "Not enough balance";
        }

        sender.balance -= amount;
        receiver.balance += amount;

        return "Transfer successful. Balance = " + sender.balance;
    }
}
