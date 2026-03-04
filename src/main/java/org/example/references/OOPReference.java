package org.example.references;

// "OOP" = Object-Oriented Programming.
//
// This file covers:
// - What a class is
// - Fields (variables inside a class)
// - Methods (functions inside a class)
// - Constructors (special methods that create objects)
// - The 'this' keyword
// - Getters and setters (encapsulation)
// - A simple inheritance example with extends / super
public class OOPReference {

    public static void main(String[] args) {

        demonstrateSimpleClassAndObject();
        demonstrateConstructorAndThis();
        demonstrateEncapsulationWithGettersSetters();
        demonstrateInheritance();
    }

    // ============================================================
    // 1. SIMPLE CLASS AND OBJECT
    // ============================================================
    //
    // KEY IDEAS:
    // - A CLASS is a blueprint (a template) that describes:
    //     - what data an object has (fields)
    //     - what an object can do (methods)
    // - An OBJECT is a real thing created from that blueprint (an instance).
    //
    // Example: A "Car" class describes general things about cars (color, speed).
    //          A specific car in your game is an object: myCar, yourCar, etc.

    public static void demonstrateSimpleClassAndObject() {

        System.out.println("=== Simple class and object ===");

        // Here we create (instantiate) an object of the inner class SimplePerson.
        // "new SimplePerson()" calls the constructor and returns an object.
        SimplePerson person = new SimplePerson();

        // We can access public fields directly here (for demo purposes).
        person.name = "Billy";
        person.age = 25;

        // Call a method on the object to print info.
        person.sayHello();

        System.out.println();
    }

    // A very simple Person-like class used only inside this reference file.
    // It shows:
    // - fields
    // - a method
    static class SimplePerson {
        // Fields (also called instance variables or attributes).
        // Every SimplePerson object will have its own copy of these.
        public String name;
        public int age;

        // Method: behavior of the object.
        // It can use the fields of the particular object it's called on.
        public void sayHello() {
            System.out.println("Hello, my name is " + name + " and I am " + age + " years old.");
        }
    }

    // ============================================================
    // 2. CONSTRUCTORS AND THE 'this' KEYWORD
    // ============================================================
    //
    // Constructor:
    // - A special method used to create objects.
    // - Has the SAME NAME as the class.
    // - Has NO return type (not even void).
    // - Runs automatically when you say "new ClassName(...)".
    //
    // 'this' keyword:
    // - Refers to the CURRENT object inside a method or constructor.
    // - Common use: to distinguish between fields and parameters with the same name.

    public static void demonstrateConstructorAndThis() {

        System.out.println("=== Constructor and 'this' ===");

        // Create two PersonWithConstructor objects using a constructor.
        PersonWithConstructor p1 = new PersonWithConstructor("Alice", 30);
        PersonWithConstructor p2 = new PersonWithConstructor("Bob", 40);

        // Call a method on each object that prints their info.
        p1.printInfo();
        p2.printInfo();

        System.out.println();
    }

    static class PersonWithConstructor {

        // These are private fields (more on private later).
        private String name;
        private int age;

        // Constructor with parameters:
        // - The parameters have the same names as the fields: name, age.
        // - Inside this constructor, "name" refers to the parameter.
        // - "this.name" refers to the field of the object.
        public PersonWithConstructor(String name, int age) {
            this.name = name; // assign the parameter to the field
            this.age = age;
        }

        // A method that prints the info about this person.
        public void printInfo() {
            System.out.println("PersonWithConstructor: name = " + this.name + ", age = " + this.age);
        }
    }

    // ============================================================
    // 3. ENCAPSULATION WITH GETTERS AND SETTERS
    // ============================================================
    //
    // Encapsulation:
    // - Hiding the internal details of a class and protecting its data.
    // - Typically you make fields private and provide public methods
    //   (getters and setters) to control access.
    //
    // Why?
    // - You can enforce rules when data is read or changed (validation).
    // - Other code does not directly mess with your fields.
    //
    // Naming conventions:
    // - Field: private int age;
    // - Getter: public int getAge() { ... }
    // - Setter: public void setAge(int age) { ... }

    public static void demonstrateEncapsulationWithGettersSetters() {

        System.out.println("=== Encapsulation with getters and setters ===");

        BankAccount account = new BankAccount("Billy", 100.0);

        // Read initial state using getters (no direct field access).
        System.out.println("Owner: " + account.getOwnerName());
        System.out.println("Balance: " + account.getBalance());

        // Deposit money via method (you could add checks inside).
        account.deposit(50.0);
        System.out.println("After depositing 50, balance: " + account.getBalance());

        // Try to withdraw more than available to see validation.
        account.withdraw(1000.0);

        System.out.println("Final balance: " + account.getBalance());
        System.out.println();
    }

    static class BankAccount {

        // Fields are private: cannot be accessed directly from outside this class.
        private String ownerName;
        private double balance;

        // Constructor to set initial values.
        public BankAccount(String ownerName, double initialBalance) {
            this.ownerName = ownerName;
            this.balance = initialBalance;
        }

        // Getter for ownerName.
        public String getOwnerName() {
            return ownerName;
        }

        // Getter for balance.
        public double getBalance() {
            return balance;
        }

        // Setter for ownerName (if you ever wanted to change it).
        public void setOwnerName(String ownerName) {
            this.ownerName = ownerName;
        }

        // Deposit method: increases balance.
        public void deposit(double amount) {
            if (amount <= 0) {
                System.out.println("Deposit amount must be positive.");
                return;
            }
            this.balance = this.balance + amount;
        }

        // Withdraw method: decreases balance if there is enough money.
        public void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("Withdrawal amount must be positive.");
            } else if (amount > this.balance) {
                System.out.println("Cannot withdraw " + amount + " - insufficient funds.");
            } else {
                this.balance = this.balance - amount;
                System.out.println("Withdrew " + amount + ", new balance = " + this.balance);
            }
        }
    }

    // ============================================================
    // 4. INHERITANCE: extends / super
    // ============================================================
    //
    // Inheritance:
    // - One class (child / subclass) can reuse and extend another class (parent / superclass).
    // - Use the 'extends' keyword: class Child extends Parent { ... }
    //
    // Why use it?
    // - To share common fields and methods.
    // - To avoid duplicating code.
    //
    // super:
    // - Refers to the parent class.
    // - Often used to call the parent's constructor or methods.
    //
    // Example below:
    // - Animal: parent class
    // - Dog: child class that extends Animal

    public static void demonstrateInheritance() {

        System.out.println("=== Inheritance (extends) ===");

        // Create an Animal object.
        Animal genericAnimal = new Animal("Some animal");
        genericAnimal.makeSound();

        // Create a Dog object (which is an Animal).
        Dog dog = new Dog("Rover");
        dog.makeSound();       // Overridden method
        dog.fetchStick();      // Method unique to Dog

        System.out.println();
    }

    // Parent (super) class.
    static class Animal {

        protected String name; // protected: visible to subclasses

        // Parent constructor.
        public Animal(String name) {
            this.name = name;
        }

        // Method that can be overridden by subclasses.
        public void makeSound() {
            System.out.println(name + " makes a generic animal sound.");
        }
    }

    // Child (sub) class.
    // Dog "is-an" Animal, so it can reuse Animal's code.
    static class Dog extends Animal {

        // Child constructor calls parent constructor using super(...).
        public Dog(String name) {
            super(name); // calls Animal(name) constructor
        }

        // Override the makeSound() method to give dog-specific behavior.
        @Override
        public void makeSound() {
            System.out.println(name + " says: Woof!");
        }

        // New method specific to Dog.
        public void fetchStick() {
            System.out.println(name + " fetches the stick.");
        }
    }
}
