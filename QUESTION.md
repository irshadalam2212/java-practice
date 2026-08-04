# Core Java Practice Question Bank (60 Questions)

========================================
MODULE 1: CLASSES & OBJECTS
========================================

Q1. Student Management System
Create a Student class with:
- studentId
- name
- marks

Methods:
- displayDetails()
- calculatePercentage()
- isPassed()

------------------------------------------------

Q2. Bank Account
Create a BankAccount class.

Fields:
- accountNumber
- accountHolderName
- balance

Methods:
- deposit()
- withdraw()
- transfer()
- checkBalance()

Validation:
- Deposit amount > 0
- Cannot withdraw more than available balance

------------------------------------------------

Q3. Library Book
Create a Book class.

Fields:
- bookId
- title
- author
- isAvailable

Methods:
- issueBook()
- returnBook()
- displayBook()

------------------------------------------------

Q4. Employee Management
Create an Employee class.

Fields:
- employeeId
- name
- salary

Methods:
- incrementSalary()
- annualSalary()
- displayDetails()

------------------------------------------------

Q5. Mobile Phone
Create a MobilePhone class.

Fields:
- brand
- model
- batteryPercentage
- powerStatus

Methods:
- powerOn()
- powerOff()
- chargeBattery()
- usePhone()

========================================
MODULE 2: CONSTRUCTORS
========================================

Q6. Product Constructor Overloading

Create constructors:

Product()
Product(String name)
Product(String name, double price)
Product(String name, double price, int quantity)

Display product details.

------------------------------------------------

Q7. Constructor Chaining

Create a Car class.

Use this() to chain constructors.

------------------------------------------------

Q8. Hospital Patient

Create Patient.

Validate:
- age
- patientId

using constructors.

========================================
MODULE 3: ENCAPSULATION
========================================

Q9. ATM Machine

Fields should be private.

Methods:
- deposit()
- withdraw()
- checkBalance()
- changePin()

------------------------------------------------

Q10. Employee Payroll

Private salary.

Provide:
- Getter
- Setter

Validate salary.

========================================
MODULE 4: INHERITANCE
========================================

Q11. Animal Hierarchy

Animal
   ↓
Dog
   ↓
GermanShepherd

Methods:
- eat()
- bark()
- guard()

------------------------------------------------

Q12. Vehicle Hierarchy

Vehicle
   ↓
Car
   ↓
ElectricCar

Methods:
- start()
- stop()
- chargeBattery()

------------------------------------------------

Q13. Company Hierarchy

Person
   ↓
Employee
   ↓
Manager

Override displayDetails()

------------------------------------------------

Q14. School Management System

Person
   ↓
Student

Teacher

Principal

Display complete information.

========================================
MODULE 5: METHOD OVERRIDING
========================================

Q15. Payment Gateway

Base class:
Payment

Method:
pay()

Implement:
- UPI
- CreditCard
- Wallet

------------------------------------------------

Q16. Notification System

Base class:
Notification

Implement:
- SMS
- Email
- WhatsApp

Override:
send()

========================================
MODULE 6: ABSTRACT CLASSES
========================================

Q17. Shape Area Calculator

Abstract class:
Shape

Abstract method:
calculateArea()

Implement:
- Circle
- Rectangle
- Triangle

------------------------------------------------

Q18. Employee Bonus Calculator

Abstract class:
Employee

Implement:
- Developer
- Tester
- HR
- Manager

Each calculates bonus differently.

------------------------------------------------

Q19. Animal Sound

Abstract class:
Animal

Implement:
- Dog
- Cat
- Cow

========================================
MODULE 7: INTERFACES
========================================

Q20. Smart Phone

Interfaces:
- Camera
- GPS
- MusicPlayer
- Fingerprint

Implement:
SmartPhone

------------------------------------------------

Q21. Online Payment

Interface:
Payment

Implement:
- PhonePe
- GooglePay
- Paytm

------------------------------------------------

Q22. Smart Home

Interfaces:
- Fan
- AC
- Light

Implement:
AlexaDevice

========================================
MODULE 8: COLLECTIONS
========================================

Q23. Student ArrayList

Store 10 Student objects.

Display all students.

------------------------------------------------

Q24. Employee List

Store Employee objects.

Find employee with highest salary.

------------------------------------------------

Q25. HashSet

Store names.

Ignore duplicate names.

------------------------------------------------

Q26. HashMap

Store:

Roll Number → Student

Search student by roll number.

------------------------------------------------

Q27. TreeSet

Store employee IDs.

Display sorted IDs.

========================================
MODULE 9: STRINGS
========================================

Q28. Reverse a String.

------------------------------------------------

Q29. Check Palindrome.

------------------------------------------------

Q30. Count vowels.

------------------------------------------------

Q31. Remove duplicate characters.

------------------------------------------------

Q32. Find most frequent character.

------------------------------------------------

Q33. Check Anagram.

------------------------------------------------

Q34. Compress String.

Example:

aaabbcc

↓

a3b2c2

========================================
MODULE 10: OBJECT CLASS
========================================

Q35. Override equals().

------------------------------------------------

Q36. Override hashCode().

------------------------------------------------

Q37. Override toString().

------------------------------------------------

Q38. Clone a Student object.

========================================
MODULE 11: GENERICS
========================================

Q39. Create Box<T>.

------------------------------------------------

Q40. Create Pair<K, V>.

------------------------------------------------

Q41. Create a Generic Method print() that prints any object.

========================================
MODULE 12: EXCEPTION HANDLING
========================================

Q42. Bank Withdrawal

Throw custom exception when balance is insufficient.

------------------------------------------------

Q43. Age Validation

Create InvalidAgeException.

------------------------------------------------

Q44. Divide Numbers

Handle ArithmeticException.

========================================
MODULE 13: MINI PROJECTS
========================================

Q45. Library Management System

Classes:
- Book
- Student
- Librarian

------------------------------------------------

Q46. Hospital Management System

Classes:
- Doctor
- Patient
- Appointment

------------------------------------------------

Q47. Shopping Cart

Classes:
- Product
- Customer
- Cart

------------------------------------------------

Q48. Movie Ticket Booking

Classes:
- Movie
- Ticket
- Customer

------------------------------------------------

Q49. Hotel Booking

Classes:
- Hotel
- Room
- Customer

------------------------------------------------

Q50. Food Delivery System

Classes:
- Restaurant
- Menu
- Customer
- Order

========================================
MODULE 14: OBJECT-ORIENTED DESIGN
========================================

Q51. Design a Parking Lot System.

------------------------------------------------

Q52. Design an Elevator System.

------------------------------------------------

Q53. Design an ATM System.

------------------------------------------------

Q54. Design a Library Management System.

------------------------------------------------

Q55. Design an Employee Management System.

------------------------------------------------

Q56. Design a Cab Booking System.

------------------------------------------------

Q57. Design a Banking System.

------------------------------------------------

Q58. Design a Railway Reservation System.

------------------------------------------------

Q59. Design an E-Commerce System.

------------------------------------------------

Q60. Design an Online Examination System.