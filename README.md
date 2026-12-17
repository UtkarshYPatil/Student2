# Student 2 - FSD-II Practical Exam

## Program 1 (E08): HttpSession Login and Logout

Folder: `Student2_P1`

Build a JSP/Servlet application with a login page, a protected welcome page and a logout function. On successful login, create an HttpSession and store the username. Display the username on the welcome page. If a user opens the welcome page without a valid session, redirect to the login page. Logout must invalidate the session and return the user to the login page.

Web app: open the folder in IntelliJ as a Maven project and deploy it to Tomcat 10/11 (e.g. SmartTomcat).

## Program 2 (H02): Bank Fund Transfer with JDBC Transaction Management

Folder: `Student2_P2`

Design a JDBC banking application with Accounts and Transactions tables. Accept sender account number, receiver account number and transfer amount. Verify that both accounts exist, the amount is positive and the sender has sufficient balance. Debit the sender, credit the receiver and insert a transaction-history record within one transaction using setAutoCommit(false). Commit only if every operation succeeds; otherwise roll back. Display balances and transaction status after completion.

Console app: open the folder in IntelliJ as a Maven project and run the class that has `main()`.

Database: MySQL `fsd2` (user `root`, password `root@123`, change in `DBConnection.java`). Create the tables with `src/main/resources/schema.sql` if present, otherwise the program creates them.
