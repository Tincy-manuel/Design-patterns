# Singleton Pattern

This folder contains an example implementation of the Singleton design pattern in Java.

Features:
- Thread-safe, lazy initialization using the Initialization-on-demand holder idiom
- Serializable-safe using readResolve
- Reflection attack protection in constructor

Usage:

```java
Singleton instance = Singleton.getInstance();
instance.doSomething();
```
