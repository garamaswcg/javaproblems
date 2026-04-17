package com.cg.local.test.designpatterns;

public class Singleton {
    // The volatile keyword ensures visibility and prevents instruction reordering
    private static volatile Singleton instance;

    // Private constructor prevents external instantiation
    private Singleton() {}

    public static Singleton getInstance() {
        // First check (without lock)
        if (instance == null) {
            // Synchronized block (only entered if instance is null)
            synchronized (Singleton.class) {
                // Second check (inside lock) to prevent multiple instances
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
