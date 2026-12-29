package io.github.jQueryousGeorge;

import java.io.BufferedReader;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.logging.Logger;

// This program's goal is to analyse properties files and check for missing keys.

// Part 1 just focuses on Java methods to access my props files and list
// the keys in those files. Simple.

/* finished program req's:
* Find every messages*.properties file and collect all the keys used in any of them.
* For each file, if it doesn't contain one of those keys, log it as missing.
*/

public class Main {
    private final static Logger LOGGER = Logger.getLogger(
            Main.class.getName()
    );

    @SuppressWarnings("UnnecessaryModifier") // for the public keyword on `main` method
    public static void main(String[] args) throws IOException {
        LOGGER.info("App is starting...");

        Path folder = Path.of("src/main/resources");
        Map<String, Set<String>> keysByFile = new TreeMap<>();
        Set<String> allKeys = new TreeSet<>();

        // Step 1: load every messages file in the folder
        try (DirectoryStream<Path> files = Files.newDirectoryStream(folder, "messages*.properties")) {
            for (Path file : files) {
                Set<String> keys = loadKeys(file);
                keysByFile.put(file.getFileName().toString(), keys);
                allKeys.addAll(keys);
            }
        }
        LOGGER.info("Files checked: " + keysByFile.keySet());

        // Step 2: check each file against the full list of keys
        for (String fileName : keysByFile.keySet()) {
            Set<String> fileKeys = keysByFile.get(fileName);

            for (String key : allKeys) {
                if (!fileKeys.contains(key)) {
                    LOGGER.warning(fileName + " is missing: " + key);
                }
            }
        }
    }

    // Reads one properties file and returns only its keys.
    private static Set<String> loadKeys(Path filePath) throws IOException {
        Properties props = new Properties();

        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            props.load(reader);
        } // reader is closed here

        return props.stringPropertyNames();
    }
}
