package io.github.jQueryousGeorge;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Main {
    public static void main(String[] args) {
        Properties props = new Properties();

       /* If you're loading per-language files like messages_fr.properties too, ResourceBundle.getBundle("messages", Locale.FRENCH) finds the right file for the language and falls back automatically when a key is missing.*/
        try (InputStream input = Main.class.getClassLoader()
                .getResourceAsStream("messages_en.properties")) {

            if (input == null) {
                System.out.println("Sorry, unable to find messages_en.properties");
                return;
            }

            props.load(input);

            // Print keys using Java 8+ forEach
            props.stringPropertyNames().forEach(System.out::println);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}