package io.github.jQueryousGeorge;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

// This program's goal is to analyse properties files and check for missing keys.

public class Main {
//    A Java `Logger` records runtime messages, errors, and diagnostic events so you
//    can monitor and debug applications without relying on `System.out.println`
    private static final Logger LOGGER =
            Logger.getLogger(Main.class.getName());
//    `io.github.jQueryousGeorge.Main`: The exact class
//    containing the `main` method Java will execute first.

    public static void main(String[] args) {
//        `new Properties();` call: Creates an empty
//        dictionary-like object built specifically to hold
//        `key=valu`e pairs from `.properties` files.
        Properties props = new Properties();
        LOGGER.info("Application starting...");

        try (InputStream input = Main.class.getClassLoader()
                .getResourceAsStream("messages_en.properties")) {

            if (input == null) {
                LOGGER.severe("Unable to find messages_en.properties");
                return;
            }

            props.load(input);
            props.stringPropertyNames()
                    .stream()
                    .sorted()
                    .forEach(key -> LOGGER.info(key));

        } catch (IOException ex) {
            LOGGER.log(Level.SEVERE, "Unable to load messages_en.properties", ex);
        }
    }
}