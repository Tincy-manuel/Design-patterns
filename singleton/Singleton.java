package singleton;

import java.io.ObjectStreamException;
import java.io.Serializable;

/**
 * Thread-safe, lazy-loaded Singleton implementation.
 * - Uses a private static inner class (Initialization-on-demand holder idiom) for lazy initialization
 * - Implements Serializable and provides readResolve to prevent creating new instance during deserialization
 * - Provides protection against reflection by throwing an exception if constructor already initialized
 */
public final class Singleton implements Serializable {
    private static final long serialVersionUID = 1L;

    // Prevent instantiation via reflection
    private static volatile boolean initialized = false;

    // Private constructor
    private Singleton() {
        if (initialized) {
            throw new IllegalStateException("Singleton instance already created. Use getInstance() to access it.");
        }
        initialized = true;
        // perform initialization...
    }

    // Initialization-on-demand holder
    private static class Holder {
        private static final Singleton INSTANCE = new Singleton();
    }

    public static Singleton getInstance() {
        return Holder.INSTANCE;
    }

    // Ensure deserialization returns the same instance
    private Object readResolve() throws ObjectStreamException {
        return Holder.INSTANCE;
    }

    // Example method
    public void doSomething() {
        System.out.println("Singleton doing something. Instance: " + this);
    }
}
