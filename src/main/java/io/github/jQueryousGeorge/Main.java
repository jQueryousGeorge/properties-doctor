package io.github.jQueryousGeorge;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Properties;
import java.util.Set;
import java.util.logging.Logger;

// This program's goal is to analyse properties files and check for missing keys.

// Part 1 just focuses on Java methods to access my props files and list
// the keys in those files. Simple.

/* finished program req's:
* For each key in the English set, if the French set doesn't
* contain it, log it as missing.
*/

public class Main {
    private final static Logger LOGGER = Logger.getLogger(
            Main.class.getName()
    );

    @SuppressWarnings("UnnecessaryModifier") // for the public keyword on `main` method
    public static void main(String[] args) throws IOException {
        LOGGER.info("App is starting...");
        Properties props = new Properties();
        Path filePath = Path.of("src/main/resources/messages_en.properties");

        try (BufferedReader messages = Files.newBufferedReader(filePath)) {
            props.load(messages);
        } // reader is closed here

        Set<String> keys = props.stringPropertyNames();

        for (String key : keys) {
            LOGGER.info(key);
        }

    }

    private static Set<String> loadKeys(Path filePath) throws IOException {

    }
}