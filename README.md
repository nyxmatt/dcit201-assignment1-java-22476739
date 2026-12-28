# DCIT 201 Assignment 1 (Java)

Name: Mathias Apusiyine Nyaaba

Student ID: 22476739

Repository: https://github.com/nyxmatt/dcit201-assignment1-java-22476739

## How to compile and run

The programs need only a JDK, version 16 or newer. Each question has its own folder and its own
section in this file. Each section gives the commands for that question, starting from the top
folder of the repository.

## Question 1: Encapsulation (Mobile Money Wallet)

### Run

```
cd q1-encapsulation && javac *.java && java WalletTest
```

### Output

```
New wallet starts at 0 (Ama): Ama Mensah (024****567): GHS 0.00
Valid deposit (Ama, 8000): true
Invalid deposit (Ama, -50): false
Invalid deposit (Ama, 0): false
Withdrawal with wrong PIN (Ama, 100): false
Withdrawal of 0 (Ama): false
Successful withdrawal (Ama, 1000): true
Transfer (Ama to Kofi, 1500): true
Transfer with wrong PIN: false
Transfer to no wallet (null): false
Transfer to the same wallet: false
Withdrawal larger than balance (Kofi, 2000): false
Withdrawal above daily limit (Ama, 3000): false
PIN change with wrong old PIN: false
PIN change to 3 digits: false
PIN change (Ama, 1234 to 5678): true
Withdrawal with old PIN (Ama, 100): false
Withdrawal with new PIN (Ama, 100): true
Phone number too short (12345) caught: Phone number must be 10 digits starting with 0
Phone number not starting with 0 caught: Phone number must be 10 digits starting with 0
PIN too short (12) caught: PIN must be exactly 4 digits
Owner name (Ama): Ama Mensah
Phone number (Ama): 0241234567
Masked phone (Ama): 024****567
Balance (Ama): GHS 5400.00
Final wallet (Ama): Ama Mensah (024****567): GHS 5400.00
Transactions (Ama): 4
Final wallet (Kofi): Kofi Boateng (020****543): GHS 1500.00
Transactions (Kofi): 1
```

### Answers

`MoMoWallet` has no `setBalance()` because a setter would let any class write a new balance without
a check. After the constructor sets the balance to 0, the balance changes only inside `deposit()`
and `withdraw()`. `deposit()` rejects amounts of 0 or less. `withdraw()` checks the PIN, the amount,
the balance and the daily limit. Both methods also add 1 to `transactionCount`, so the count always
matches the changes made to the balance.

`MoMoWallet` has no `getPin()` because no other class needs to read the PIN. A caller passes a PIN
to `withdraw()`, `transfer()` or `changePin()`, and the wallet compares that PIN with the stored
one. If `getPin()` existed, any code holding a wallet object could read the PIN and then use it to
withdraw the owner's money.

If `balance` were public, any class could run a line such as `ama.balance = -500` or
`ama.balance = 1000000`. The compiler would accept both lines. The wallet could then hold a negative
balance or money that nobody deposited, `transactionCount` would not change, and the PIN and
`DAILY_LIMIT` checks would be skipped.

One limit of this design is that the assignment gives no rule for starting a new day, so
`withdrawnToday` never goes back to 0 while the program runs.

## Question 2: Inheritance (Transport Fares)

### Run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Trotro details: Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Trotro fare for 20 km: GHS 21.00
Taxi details: Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Taxi fare for 20 km: GHS 48.00
Intercity bus details: Reg: AS-4321-22 | Capacity: 50 | Company: Savannah Express
Intercity bus fare for 20 km: GHS 50.00
VIP bus details: Reg: GE-9876-25 | Capacity: 30 | Company: Volta Coaches | Wi-Fi: Yes
VIP bus fare for 20 km: GHS 105.00
Plain vehicle details: Reg: GR-1111-20 | Capacity: 15
Plain vehicle fare for 20 km: GHS 35.00
Taxi without A/C details: Reg: GT-2222-21 | Capacity: 4 | A/C: No
Taxi without A/C fare for 20 km: GHS 40.00
VIP bus without Wi-Fi details: Reg: GE-3333-22 | Capacity: 30 | Company: Volta Coaches | Wi-Fi: No
VIP bus without Wi-Fi fare for 20 km: GHS 105.00
Registration getter (taxi): GT-2222-21
Capacity getter (taxi, always 4): 4
Company getter (VIP bus): Volta Coaches
```

### Class hierarchy

```
Vehicle
|
+-- Trotro
+-- Taxi
+-- IntercityBus
    |
    +-- VipBus
```

`Vehicle` holds the registration number, the capacity, the base fare and the normal fare formula.
`Trotro`, `Taxi` and `IntercityBus` extend `Vehicle` directly. `VipBus` extends `IntercityBus`, so
it inherits the company as well as everything in `Vehicle`.

### Overriding `getRegistrationNumber()` in `Taxi`

I added this method to `Taxi` as an experiment:

```java
@Override
public String getRegistrationNumber() {
    return "HIDDEN";
}
```

The compiler rejected the class with this error:
```
Taxi.java:31: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error

Compilation exited abnormally with code 1 at Mon Dec 28 04:26:12, duration 0.27 s
```
`Vehicle` declares `getRegistrationNumber()` as `final`, and a subclass cannot override a `final`
method. `Taxi` inherits the method and can call it, but `Taxi` cannot replace it. This rule protects
the registration number: every vehicle returns the value given to the `Vehicle` constructor, and no
subclass can return a different one. I removed the method after the experiment.

## Question 3: Polymorphism (Staff Payroll)

### Run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
Employee: S001 | Abena Owusu | Salaried | Pay: GHS 4500.00
Employee: H001 | Yaw Darko | Hourly | Pay: GHS 4375.00
Employee: C001 | Efua Asante | Commission | Pay: GHS 2750.00
Employee: I001 | Kojo Addo | Intern | Pay: GHS 1200.00
Total payroll: GHS 12825.00
Default bonus, 10% (Yaw Darko): GHS 437.50
Chosen bonus, 15% (Yaw Darko): GHS 656.25
Description: Abena Owusu is on a fixed amount of GHS 4500.00
Description: Yaw Darko worked 170.0 hours
Description: Efua Asante sold GHS 15000.00
Description: Kojo Addo is on a fixed amount of GHS 1200.00
Hourly pay, 100 hours at 25: GHS 2500.00
Hourly pay, 160 hours at 25: GHS 4000.00
Name getter: Yaw Darko
Staff ID getter: H001
```

### Answers

Compile-time polymorphism is in the two `calculateBonus` methods in `Payroll`. They are overloaded:
they have the same name but different parameters. The compiler chooses one from the arguments in the
call, before the program runs. `calculateBonus(yaw)` uses the one-argument version, and
`calculateBonus(yaw, 15)` uses the version that also takes a percentage.

Run-time polymorphism is in the overridden methods `calculatePay()` and `getRole()`.
`HourlyEmployee` and `CommissionEmployee` override both methods, and `Intern` overrides only
`getRole()`. `Payroll.totalPayroll()` calls `e.calculatePay()` on every element of the array, and
Java chooses the version to run while the program is running, from the class of the actual object.

Each employee prints the correct role because the type `Employee[]` describes only the variables
that refer to the objects. The array type does not change the objects. The second element of the
array is still an `HourlyEmployee` object. When `toString()` in `Employee` calls `getRole()`, Java
runs the version that belongs to the class of the object. Here that is the `getRole()` in
`HourlyEmployee`, which returns `"Hourly"`. If `toString()` printed a role stored in `Employee`
instead of calling `getRole()`, the subclasses could not change the role by overriding `getRole()`.

## Question 4: Abstraction (Student Notification Service)

### Run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
Long SMS length: 200 characters
SMS cost, 160 characters: GHS 0.05
SMS cost, 161 characters: GHS 0.10
Send result: SMS to 0241234567: Lecture moved to 10:30 am toda... (cost: GHS 0.05)
Send result: SMS to 0551234567: Bring your ID card. Bring your... (cost: GHS 0.10)
Send result: Email to ama.mensah@example.com: Your results are ready. (cost: GHS 0.00)
Send result: Push to tok_a1b2c3d4: The library closes at 8 pm. (cost: GHS 0.00)
Send result: FAILED: invalid SMS recipient 12345
Send result: FAILED: invalid Email recipient ama.mensah.example.com
Send result: FAILED: invalid Email recipient ama.mensah@localhost
Send result: FAILED: invalid Push recipient key_a1b2c3d4
Send result: FAILED: invalid Push recipient tok_123
Total cost of valid notifications: GHS 0.15
Schedule result: SMS to 0241234567 scheduled for 2027-01-15 09:00
Schedule result: SMS to 0551234567 scheduled for 2027-01-15 09:00
Schedule result: Email to ama.mensah@example.com scheduled for 2027-01-15 09:00
```

### Trying `new Notification(...)` in `main`

I added this line at the start of `main` in `NotificationTest` as an experiment:

```java
Notification test = new Notification("0241234567", "Hello");
```

The compiler rejected the line with this error:

```
NotificationTest.java:3: error: Notification is abstract; cannot be instantiated
        Notification test = new Notification("0241234567", "Hello");
                            ^
1 error
```

`Notification` is an abstract class, and Java does not allow objects of an abstract class. The
methods `getChannel()`, `isValidRecipient()` and `getCost()` have no body in `Notification`, and
`send()` calls all three. A plain `Notification` object would have no code to run for those calls.
`SmsNotification`, `EmailNotification` and `PushNotification` supply the missing methods, so Java
allows objects of those classes. I removed the line after the experiment.

### Why `Notification` is an abstract class and `Schedulable` is an interface

`Notification` is an abstract class because every channel shares the same data and code: the
`recipient` and `message` fields, the constructor, the getters and `send()`. An interface cannot
hold private fields for each object or have a constructor, so each channel would have to repeat that
code.

`Schedulable` is an interface because it describes one ability that only some channels have, and it
has no data to share. `SmsNotification` and `EmailNotification` implement `Schedulable`, but
`PushNotification` does not. If `schedule()` were an abstract method in `Notification`, then
`PushNotification` would also have to supply it. `Schedulable` could not be a second parent class
either, because a Java class can extend only one class, and the channels already extend
`Notification`.

### AI Use declaration
I used the clankers to clarify programming concepts and explain error messages encountered during development.
All implementation and code modifications were carried out by me.
