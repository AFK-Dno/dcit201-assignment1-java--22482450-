# dcit201-assignment1-java--22482450-
DCIT 201 Assignments

**Name : Afadu Francis Kwabena.**

**Student Id: 22482450**

### **q1-encapsulation**
- How to run code

To run code you require Java 17 or better. After setting up on your device, oprn the test file in the folder and run.


- Output

========== STARTING BALANCES ==========
Wallet A -> Ama Mensah (024**567): GHS 0.00
Wallet B -> Kofi Boateng (020**543): GHS 0.00

========== WALLET A: AMA ==========
Deposit GHS 8000                           SUCCESS
Deposit GHS -50 (Amount cannot be negative) REJECTED
Withdraw GHS 100 (wrong PIN)               REJECTED
Withdraw GHS 500                           SUCCESS

========== TRANSFERS: WALLET A TO WALLET B ==========
Transfer GHS 300 from Ama to Kofi          SUCCESS
Transfer to Invalid wallet                 REJECTED
Transfer from Ama to herself               REJECTED
Wallet A -> Ama Mensah (024**567): GHS 7200.00
Wallet B -> Kofi Boateng (020**543): GHS 300.00

========== LIMITS ==========
Kofi withdraws GHS 1000 (over balance)     REJECTED
Ama withdraws GHS 4500 (over daily limit)  REJECTED

========== WALLET A: PIN CHANGE ==========
Change PIN (wrong old PIN)                 REJECTED
Change PIN (new PIN must be 4 numbers)     REJECTED
Change PIN                                 SUCCESS
Withdraw GHS 10 with the old PIN           REJECTED

========== INVALID NEW WALLETS ==========
Rejected: Phone number must be 10 digits starting with 0
Rejected: PIN must be exactly 4 digits

========== FINAL SUMMARY ==========
Wallet A -> Ama Mensah (024**567): GHS 7200.00
Wallet B -> Kofi Boateng (020**543): GHS 300.00
Transactions for Wallet A: 3
Transactions for Wallet B: 1

- Answer to in your README question.
  
  There is no setBalance() because the balance must only through a valid deposit withdrawal or transfer. There is no getPin() because Pin is private and is required to for verification and authentication of wallet user the class only needs to check if the input PIN is correct.
