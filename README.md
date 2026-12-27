# dcit201-assignment1-java--22482450-
DCIT 201 Assignments

**Name : Afadu Francis Kwabena.**

**Student Id: 22482450**



# **q1-encapsulation**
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



# **q2-inheritance**
- How to run code

To run code you require Java 17 or better. After setting up on your device, oprn the test file in the folder and run.


- Output

TRANSPORT FARES FOR A 20 KM TRIP

========== VEHICLE ==========

Reg: GR-1234-24 | Capacity: 15

Fare: GHS 35.00

========== TROTRO ==========

Reg: GT-2345-23 | Capacity: 15 | Route: Madina - Circle

Fare: GHS 19.00

========== TAXI ==========

Reg: GW-3456-22 | Capacity: 4 | A/C: Yes

Fare: GHS 48.00

========== INTERCITY BUS ==========

Reg: AS-4567-24 | Capacity: 45 | Company: STC

Fare: GHS 70.00

========== VIP BUS ==========

Reg: GE-5678-25 | Capacity: 33 | Company: VIP Jeoun | Wi-Fi: Yes

Fare: GHS 105.00

========== SUMMARY ==========

Type            Reg          Fare (GHS)

VEHICLE         GR-1234-24        35.00

TROTRO          GT-2345-23        19.00

TAXI            GW-3456-22        48.00

INTERCITY BUS   AS-4567-24        70.00

VIP BUS         GE-5678-25       105.00

- Answer to in your README question.
 Error

.\Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle

    public String getRegistrationNumber() {
    
                  ^
  overridden method is final
  
1 error

This is because the method is declared final in Vehicle  so no subclass can override it.


# **q3-polymorphism**

- How to run code

To run code you require Java 17 or better. After setting up on your device, oprn the test file in the folder and run.


- Output

TRANSPORT FARES FOR A 20 KM TRIP

========== STAFF PAY (ID | Name | Role | Pay) ==========

E001 | Abena Owusu | Salaried | GHS 4500.00

E002 | Yaw Darko | Hourly | GHS 4375.00

E003 | Efua Asante | Commission | GHS 3500.00

E004 | Kwame Ofori | Intern | GHS 1200.00

========== TOTAL PAYROLL ==========

Total: GHS 13575.00

========== BONUS FOR ABENA OWUSU ==========

Default bonus (10%): GHS 450.00

Custom bonus (15%):  GHS 675.00

========== STAFF DETAILS ==========

Abena Owusu is on a fixed amount

Yaw Darko worked 170.0 hours

Efua Asante sold GHS 30000.00

Kwame Ofori is on a fixed amount


- Answer to in your README question.

  The two calculateBonus methods in Payroll (overloading) show compile-time polymorphism and the overriding of calculatePay() and getRole used by the toString() show run-time polymorphism.

  The array type Employee[] only decides which methods we may call. Each method is still an object of its own class, and Java runs that class's version of an overridden method while the program is running.


# **q4-abstraction**

- How to run code

To run code you require Java 17 or better. After setting up on your device, oprn the test file in the folder and run.


- Output

========== SENDING NOTIFICATIONS ==========

1. SMS to 0241234567: Lecture moved to Room 2. (GHS 0.05)
   
2. SMS to 0209876543: Reminder: exams begin soon. Re... (GHS 0.10)
   
3. Email to student@st.ug.edu.gh: Your results are now available... (GHS 0.00)
   
4. FAILED: invalid recipient for Email: wrong.address
 
5. Push to tok_abc12345: Assignment 1 is due. (GHS 0.00)

========== TOTAL COST ==========

GHS 0.15

========== SCHEDULING (SMS and email only) ==========

SMS to 0241234567 scheduled for 2027-01-15 09:00

SMS to 0209876543 scheduled for 2027-01-15 09:00

Email to student@st.ug.edu.gh scheduled for 2027-01-15 09:00

- Answer to in your README question.

Demo.java:3: error: Notification is abstract; cannot be instantiated 

    Notification n = new Notification("a", "b");
    
                  ^
1 error

Notification is abstract: it has methods with no body (getChannel(), isValidRecipient(), getCost()), so Java does not allow an object of it. We create a subclass object instead.Notification is an abstract class because all notifications share fields, a constructor and the send() code. Schedulable is an interface because it is only an ability that some channels have (SMS and email, not push). A class can extend only one class but can implement several interfaces


# How AI was used.

AI was used to help explain instructions that were unclear. It was also used to explain error messages and give suggestions on how to fix the errors and write code better.

# Public repository link
https://github.com/AFK-Dno/dcit201-assignment1-java--22482450-
