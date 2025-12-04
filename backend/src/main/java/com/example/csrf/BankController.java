package com.example.csrf;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

@RestController
public class BankController {

    @GetMapping("/login")
    public String login(HttpSession session) {
        String username = "BLANK";
        int balance = 0;

        if (session == null || session.getAttribute("user") == null) {
            username = "alice";
            balance = 10000;
            session.setAttribute("user", username);
            session.setAttribute("balance", balance);
        } else {
            username = (String) session.getAttribute("user");
            balance = (Integer) session.getAttribute("balance");
        }
        return "<h1>Fake Bank</h1>" +
                "<p>Logged in as: " + username + "</p>" +
                "<p>Balance: " + balance + "</p>" +
                "<form method='POST' action='/transfer'>" +
                "To: <input name='to' value='bob'/><br>" +
                "Amount: <input name='amount' value='100'/><br>" +
                "<button type='submit'>Transfer</button>" +
                "</form>";
    }

    @GetMapping("/balance")
    public String balance(HttpSession session) {
        if (session == null || session.getAttribute("user") == null) {
            return "<h1>Fake Bank  NOT logged in.</h1>";
        } else {
            int balance = (Integer) session.getAttribute("balance");
            String username = (String) session.getAttribute("user");
            return username + "  <h1>Balance: " + balance + "</h1>";
        }

    }

    @PostMapping("/transfer")
    public String transfer(@RequestParam String to, @RequestParam int amount, HttpSession session) {
        Object u = session.getAttribute("user");
        Object b = session.getAttribute("balance");
        if (u == null || b == null) return "Not logged in.";

        int bal = (int) b;
        if (amount <= 0) return "Invalid amount.";
        if (amount > bal) return "Not enough balance.";

        bal -= amount;
        session.setAttribute("balance", bal);

        return "Transfer OK! From alice → " + to + " : " + amount + "<br>New balance: " + bal;
    }
}
