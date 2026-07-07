package org.example;

import io.micronaut.runtime.Micronaut;

/**
 * Micronaut application entry point for the Transaction Processing System.
 * Starts an HTTP server with Netty on port 8080 with lightweight Virtual Thread support.
 */
public class App {

    public static void main(String[] args) {
        Micronaut.run(App.class, args);
    }
}
