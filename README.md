BankWebClient-Server
This repository contains a simple Java-based Web Service (SOAP/JAX-WS) that simulates a basic banking system. The project is split into two main components: a server that hosts the banking services, and a client interface to interact with those services.

🏗️ Project Architecture
The project consists of two modules:

BankWebServer: The backend web service that maintains user account data (in-memory) and exposes several SOAP operations for banking.
BankWebClient: The front-end web application (JSP/Servlet based) that consumes the SOAP web service to allow users to interact with their accounts over a web browser.

⚙️ Core Features
The BankService exposes the following core operations:

Login: Authenticates users using their username and password.
Get Balance: Retrieves the current available balance for the logged-in user.
Deposit: Allows users to add funds to their account.
Withdraw: Allows users to withdraw funds, enforcing checks to ensure they have a sufficient balance.
Transfer: Allows users to transfer funds from their account to another user's account safely.

👥 Built-in Test Accounts
Because data is currently stored in-memory (using a HashMap), the server initializes with the following default test accounts:

Username	Password	Initial Balance
Abdelrhman	20223940	10,000
Mohamed	20224655	50,000

🚀 Technologies Used
Java (JAX-WS for SOAP Web Services)
GlassFish / Tomcat Server (or any compatible Java EE server)
JSP / Servlets (For the Client UI)
