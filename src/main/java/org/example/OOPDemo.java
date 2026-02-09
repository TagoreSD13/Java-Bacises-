package org.example;

/*
 This program demonstrates:
 Class & Object
 Inheritance
 Polymorphism
 Abstraction
 Encapsulation
 this & super
 Constructors
*/

public class OOPDemo {

    public static void main(String[] args) {

        // Object creation (Polymorphism)
        Bank bank1 = new SBI("Tony");
        Bank bank2 = new HDFC("Tony");

        bank1.openAccount();
        bank1.showInterest();

        System.out.println("----------------");

        bank2.openAccount();
        bank2.showInterest();
    }
}

/* -------------------- ABSTRACTION -------------------- */
// Abstract class hides implementation details
abstract class Bank {

    // Encapsulation (private data)
    private String customerName;

    // Constructor
    Bank(String customerName) {
        this.customerName = customerName; // this = current object
    }

    // Concrete method
    public void openAccount() {
        System.out.println("Account opened for: " + customerName);
    }

    // Abstract method (Polymorphism)
    abstract void showInterest();
}

/* -------------------- INHERITANCE -------------------- */
class SBI extends Bank {

    // Constructor using super
    SBI(String customerName) {
        super(customerName); // calling parent constructor
    }

    // Polymorphism (method overriding)
    @Override
    void showInterest() {
        System.out.println("SBI Interest Rate: 7%");
    }
}

class HDFC extends Bank {

    HDFC(String customerName) {
        super(customerName);
    }

    @Override
    void showInterest() {
        System.out.println("HDFC Interest Rate: 8%");
    }
}

