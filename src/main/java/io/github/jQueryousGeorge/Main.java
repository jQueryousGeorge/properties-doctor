package io.github.jQueryousGeorge;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

// This program's goal is to analyse properties files and check for missing keys.

public class Main {
    private static final Logger LOGGER =
            Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        Properties props = new Properties();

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