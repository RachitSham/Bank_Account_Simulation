# Bank_Account_Simulation

🌟 Code Work Flow:-

🔹 Create account: generates account number and stores account with initial deposit and a transaction record.

🔹 Deposit: increases balance and appends a deposit transaction.

🔹 Withdraw: checks balance, reduces it, and adds withdrawal transaction.

🔹 Transfer: performs withdraw on source and deposit to destination; also records explicit transfer_in/transfer_out transactions.

🔹 Statement: prints transaction history and current balance.

📌  Architecture: Simple layered design:

🔹 model — Account, Transaction, TransactionType.

🔹 service — AccountService (business logic; in-memory store).

🔹 exception — InsufficientFundsException.

🔹 app — BankApp (user interaction).

📌 Key design choices:

🔹 BigDecimal for money to avoid floating point errors.

🔹 ConcurrentHashMap for thread-safe in-memory accounts.

🔹 synchronized on account-level methods to maintain balance consistency.

🔹 Transaction history stored per account for audit/statement.

📌 References :-

🔹 I used ChatGPT to refine the grammar and structure of the key points explaining my code .

🔹 For Code Review and for exception came in the application I Used ChatGpt.

🔹 Additionally, I referred to GeeksforGeeks [https://www.geeksforgeeks.org] for conceptual guidance and coding references to ensure clarity and correctness in my implementation.
