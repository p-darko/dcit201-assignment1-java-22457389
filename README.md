# dcit201-assignment1-java-22457389
DCIT LAB ASSIGNMENT
a. Name: Prince Boama-Darko
    Student ID: 22457389
b. Link: https://github.com/p-darko/dcit201-assignment1-java-22457389

c. Question 1
cd q1-encapsulation
javac *.java
java WalletTest

Question 2:
cd q2-inheritance
javac *.java
java VehicleTest

Question 3:
cd q3-polymorphism
javac *.java
java PayrollTest

Question 4:
cd q4-abstraction
javac *.java
java NotificationTest


d. OutPut for Question 1:
Valid deposit: true
Invalid deposit: false
Valid withdrawal: true
Invalid withdrawal (wrong pin): false
Transfer wallet1 to wallet2: true
Withdrawal larger than balance: false
Withdrawal that breaks the daily limit: false
Change pin with correct old pin: true
Invalid phone number caught: Invalid phone number
Prince Boama-Darko (055****441):  GHS 4000.00
Gloria Boama-Darko (024****505):  GHS 500.00


Output for Question 2:
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00

Reg: GW-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: GT-9012-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 55.00

Reg: GE-3456-24 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 90.00

Output for Question 3:
Staff ID: MMC-2022 Name: Lebron James Role: Salaried Pay: 5000.0
Staff ID: MMC-2021 Name: Elon Musk Role: Hourly Pay: 4375.0
Staff ID: MMC-2023 Name: The Goat NF Role: Commission Pay: 4000.0
Staff ID: MMC-2024 Name: Martin Luther Role: Intern Pay: 1200.0
Total payroll: 14575.0
Bonus (10%): 500.0
Bonus (15%): 750.0
Lebron James is on a fixed amount.
Elon Musk worked 170.0 hours.
The Goat NF sold GHS 20000.00.
Martin Luther is on a fixed amount.

Output for Question 4:
[SMS] To: 0241234567 | Message: DCIT 201 lecture moved to 10am... | Cost: GHS 0.05
[SMS] To: 0559876543 | Message: Reminder: Remember to plan the... | Cost: GHS 0.05
[Email] To: pboama-darko@ug.edu.gh | Message: Today's class has been moved t... | Cost: GHS 0.00
[Push] To: tok_yawbabone | Message: Assignment due tomorrow | Cost: GHS 0.00
[SMS] To: 12345 | Message: Remember to meet with the lect... | Cost: GHS 0.05
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2026-12-28 08:00
SMS to 0559876543 scheduled for 2026-12-28 08:00
Email to pboama-darko@ug.edu.gh scheduled for 2026-12-28 08:00
SMS to 12345 scheduled for 2026-12-28 08:00

e. Answer to Question 1 in your README:
The class has no setBalance() method because the balance should only change through deposit(), withdraw(), and transfer(), which make sure amounts are positive, verify the PIN, prevent overdrafts, enforce the GHS 5,000.00 daily limit, and keep 
withdrawnToday and transactionCount updated. It has no getPin() method because the PIN is private security information that should only be checked inside the class rather than exposed where outside code could read or leak it. If balance were public, any code outside the class could set it to a negative or fake value, withdraw money without a PIN or enough funds, bypass the daily limit, and leave withdrawnToday and transactionCount out of sync with the actual balance.

Answer to Question 2 in your README:
Hierachy:
Vehicle
|----Trotro
|----Taxi
|----IntercityBus
    |---- VipBus

Compiler Error:
getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final
Explanation:
Explanation:
When I tried to override getRegistrationNumber() in Taxi , Java stopped it at compile time because the method is declared final in Vehicle. Marking a method final prevents subclasses from overriding it, which keeps every vehicle's registration number fixed to the value stored in Vehicle instead of letting subclasses change it.

Answer to Question 3 in your README:
Compile-time polymorphism shows up in Payroll.java with the two calculateBonus methods (one that just takes an employee and another that also takes a percent). They share the same name but take different inputs, so Java figures out which one to use before the program even runs. Run-time polymorphism shows up where HourlyEmployee and CommissionEmployee override calculatePay(), and where HourlyEmployee, CommissionEmployee, and Intern override getRole(). That happens while the program is running when Payroll.totalPayroll adds up everyone's pay and when PayrollTest prints each employee. Even though the array type is Employee[], that is just the general label for the list. Each spot inside still holds the actual object (Employee, HourlyEmployee, CommissionEmployee, or Intern), so when toString() calls getRole() and calculatePay(), Java checks what the object really is and runs that class' own version.

Answer to Question 4 in your README:
Notification is abstract; cannot be instantiated:
new Notification(...) didn't run because Notification is an abstract class, and you cannot create an object directly from an abstract class.

Notification is an abstract class because all the notifications share the same basic stuff like recipient, message, and send(). Schedulable is an interface because only SMS and Email can be scheduled, while Push cannot.

f. I used Gemini AI to help explain certain concepts like abstraction especially and to help explain why certain unseen errors came about.