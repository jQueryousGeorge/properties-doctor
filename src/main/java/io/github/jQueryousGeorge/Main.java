package io.github.jQueryousGeorge;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

// This program's goal is to analyse properties files and check for missing keys.

// Part 1 just focuses on Java methods to access my props files and list
// the keys in those files. Simple.

/* pieces:
*
*
(A) ** Logger **: built-in class -> logs / records messages/events while an app runs.
>>> `Logger` acts like a print statement, so just grab the keys from the `Properties` collection and print them to the console.
*
*
(B) ** Properties ** -> java class that acts as a collection; takes key-value pairs and stores them.
>>> Applying it: the Properties will be used to store the keys from the properties files - sent to our Main,java program. -- I assume `Logger` will ask for the Properties values to log the data to the console(??).
*
*
(C) ** BufferedReader ** -> Java class that wraps another `Reader` (like `FileReader` or `InputStreamReader`) to read text in chunks w/ an  in-memory buffer, cutting down on disk/stream reads.
*
*
*/

public class Main {
    private final static Logger LOGGER = Logger.getLogger(
            Main.class.getName()
    );

    public static void main(String[] args) throws IOException {
        LOGGER.info("App is starting...");
        Properties props = new Properties();
        Path filePath = Path.of("src/main/resources/messages_en.properties");

    }
}