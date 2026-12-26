# Question 2: Inheritance and Polymorphism

## 1. Class Hierarchy

```text
                 Vehicle
              /     |      \
          Trotro   Taxi   IntercityBus
                              |
                            VipBus
```

- Trotro, Taxi, and IntercityBus inherit from Vehicle.
- VipBus inherits from IntercityBus.

## 2. Experiment with the final Method

The `getRegistrationNumber()` method in the Vehicle class is declared as `final`.

I attempted to override this method in the Taxi class.

### Code Attempted

```java
@Override
public String getRegistrationNumber() {
    return "Taxi Registration";
}
```

### Compiler Error

The compiler reports an error because a final method cannot be overridden by a subclass.

### Explanation

In Java, the `final` keyword prevents a method from being overridden by subclasses. Since `getRegistrationNumber()` is declared as final in the Vehicle class, the Taxi class cannot provide its own implementation of that method.