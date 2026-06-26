<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Bank Client</title>
    <style>
        body {
            font-family: "Segoe UI", Tahoma, sans-serif;
            background: linear-gradient(135deg, #f0f4ff, #d9e4ff);
            min-height: 100vh;
            margin: 0;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .card {
            width: 450px;
            background: rgba(255, 255, 255, 0.95);
            backdrop-filter: blur(12px);
            border-radius: 16px;
            padding: 35px 30px;
            box-shadow: 0 20px 50px rgba(0,0,0,0.12);
            transition: transform 0.3s ease;
        }

        .card:hover {
            transform: translateY(-5px);
        }

        h2 {
            text-align: center;
            color: #1f3c88;
            margin-bottom: 30px;
            font-size: 26px;
        }

        .field {
            margin-bottom: 18px;
        }

        .field label {
            font-size: 14px;
            color: #555;
            display: block;
            margin-bottom: 6px;
        }

        .field input {
            width: 100%;
            padding: 12px 15px;
            border-radius: 10px;
            border: 1px solid #ccc;
            font-size: 15px;
            transition: all 0.25s ease;
        }

        .field input:focus {
            outline: none;
            border-color: #1f3c88;
            box-shadow: 0 0 8px rgba(31,60,136,0.2);
        }

        .actions {
            display: flex;
            flex-wrap: wrap;
            gap: 12px;
            margin-top: 20px;
        }

        .actions button {
            flex: 1 1 48%;
            padding: 12px 0;
            border-radius: 10px;
            border: none;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
            transition: all 0.25s ease;
            color: #fff;
        }

        .login    { background: linear-gradient(45deg, #1f3c88, #3a5cc9); }
        .balance  { background: linear-gradient(45deg, #17a2b8, #39c0d6); }
        .deposit  { background: linear-gradient(45deg, #28a745, #5cd65c); }
        .withdraw { background: linear-gradient(45deg, #f0ad4e, #ffc107); color: #000; }
        .transfer { background: linear-gradient(45deg, #dc3545, #ff5c5c); }

        .actions button:hover {
            opacity: 0.9;
            transform: translateY(-2px);
        }

        .result {
            margin-top: 25px;
            padding: 15px;
            border-radius: 12px;
            background: #eef2ff;
            color: #1f3c88;
            text-align: center;
            font-weight: 600;
            transition: all 0.3s ease;
        }

        .result.error {
            background: #ffe6e6;
            color: #c0392b;
        }

        .result.success {
            background: #e6ffed;
            color: #27ae60;
        }

        @media (max-width: 500px) {
            .card {
                width: 90%;
                padding: 25px 20px;
            }

            .actions button {
                flex: 1 1 100%;
            }
        }
    </style>
</head>

<body>
<div class="card">
    <h2>Bank Service Client</h2>

    <form method="post">
        <div class="field">
            <label>Username</label>
            <input type="text" name="user">
        </div>

        <div class="field">
            <label>Password</label>
            <input type="password" name="pass">
        </div>

        <div class="field">
            <label>Amount</label>
            <input type="text" name="amount">
        </div>

        <div class="field">
            <label>Transfer To</label>
            <input type="text" name="target">
        </div>

        <div class="actions">
            <button class="login" name="action" value="login">Login</button>
            <button class="balance" name="action" value="balance">Balance</button>
            <button class="deposit" name="action" value="deposit">Deposit</button>
            <button class="withdraw" name="action" value="withdraw">Withdraw</button>
            <button class="transfer" name="action" value="transfer">Transfer</button>
        </div>
    </form>

    <%
        try {
            String action = request.getParameter("action");
            bankservice.BankService_Service service = new bankservice.BankService_Service();
            bankservice.BankService port = service.getBankServicePort();

            if (action != null) {
                String resultClass = "success";
                out.println("<div class='result'>");

                if (action.equals("login")) {
                    String user = request.getParameter("user"); // <-- fixed
                    String pass = request.getParameter("pass");

                    if (port.login(user, pass)) {
                        session.setAttribute("user", user);
                        out.println("Login successful");
                    } else {
                        out.println("Invalid username or password");
                        resultClass = "error";
                    }
                } else {
                    // other actions require login
                    String user = (String) session.getAttribute("user");
                    if (user == null) {
                        out.println("Please login first");
                        resultClass = "error";
                    } else {
                        if (action.equals("balance")) {
                            out.println("Your balance is: " + port.getBalance(user));
                        } else if (action.equals("deposit")) {
                            double amt = Double.parseDouble(request.getParameter("amount"));
                            out.println(port.deposit(user, amt));
                        } else if (action.equals("withdraw")) {
                            double amt = Double.parseDouble(request.getParameter("amount"));
                            out.println(port.withdraw(user, amt));
                        } else if (action.equals("transfer")) {
                            String target = request.getParameter("target");
                            double amt = Double.parseDouble(request.getParameter("amount"));
                            out.println(port.transfer(user, target, amt));
                        }
                    }
                }

                out.println("</div>");
            }
        } catch (Exception e) {
            out.println("<div class='result error'>Error: " + e.getMessage() + "</div>");
        }
    %>
</div>
</body>
</html>
