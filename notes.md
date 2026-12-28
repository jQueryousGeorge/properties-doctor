# Properties Doctor: Notes

## Project goal

Properties Doctor compares `.properties` files and reports keys that one file has and another is missing.

- **Part 1 (done for English)**: read `messages_en.properties` and log its keys.
- **Next (not written yet)**: load the French keys too, and report any English key that French lacks. Expected result: `farewell`.

---

## Lecture 1: Reading Keys from a `.properties` File

### The big picture

```text
Path -> BufferedReader -> Properties -> Set<String> -> for-each loop -> Logger
```

- `Path`: says where the file is.
- `Files`: toolbox of static methods for working with files.
- `BufferedReader`: reads the file's text.
- `Properties`: stores the key-value pairs.
- `Set<String>`: holds just the keys, with no duplicates.
- `Logger`: prints the messages you give it.

### Lesson 1: What goes in, what comes out

**Confusion:** "`newBufferedReader` wants a `BufferedReader`, not a `Path`?"

It takes a `Path` and returns a `BufferedReader`. The variable's type must match what the method RETURNS, not the class the method lives on.

```java
Files messages = Files.newBufferedReader(filePath);          // wrong
BufferedReader messages = Files.newBufferedReader(filePath); // right
```

### Lesson 2: Closing resources

**Confusion:** a bare `try { }`, and what "open" means.

An **open reader** is a live connection to a file, and it should be closed after use.

*Try-with-resources* closes it automatically, even if an error occurs. A plain `try` needs a `catch` or `finally`.

> `try-with-resources` means the params in the `( )` (e.g., `try (BufferedReader messages = Files.newBufferedReader(filePath)) {`).

```java
try (BufferedReader messages = Files.newBufferedReader(filePath)) {
    props.load(messages);
} // closed here
```

### Lesson 3: Where the keys go

**Confusion:** "Do I need to define a Set of Strings? Where do I store the keys?"

`Set keys;` only declares a variable; it has no value yet. `load` fills `props`, then `stringPropertyNames()` returns a finished *set* to store.

- Order matters: before `load`, `props` is empty.

```java
Set<String> keys = props.stringPropertyNames();
```

`<String>` says what the set contains.

### Lesson 4: Choosing a loop

**Mistake:** `while (keys)` with nobody.

`while` needs a true/false condition, and a set isn't one. To visit every item, use `for-each`:

```java
for (String key : keys) {   // "for each key in keys"
    LOGGER.info(key);
}
```

### Lesson 5: Who does what

**Confusion:** "I assume `Logger` will ask for the `Properties` values(??)"

Neither object knows about the other. My code takes the keys from `props` and hands them to `LOGGER`.

### Check yourself (answer without looking up)

1. Why is `messages` a `BufferedReader` and not a `Files`?
   - Because
2. What happens if you ask for the keys before calling `load`?
3. When does the reader close, and what closes it?
4. Why doesn't `while (keys)` compile?
5. Why might the keys print in a different order from the file?

---

## Lecture 2: How Java Is Structured (and How to Read the Docs)

### The confusion

"I was looking for the `.of()` method in the `Files` documentation, but `Path` is actually a 'modifier and type' of `Files`?"

`Path` isn't part of `Files`. They are two separate types that work together.

### Lesson 1: Reading the docs table

"Modifier and Type" is only a column heading. It describes what each method **gives back**.

| Modifier and Type | Method |
|---|---|
| `static BufferedReader` | `newBufferedReader(Path path)` |
| `static Path` | `createFile(Path path, ...)` |

- **Modifier**: `static` (see Lesson 4).
- **Type**: the return type, meaning what you get back.
- **In the parentheses**: what you must pass in.

So `Path` in that column on the `Files` page means "this method returns a `Path`".

### Lesson 2: Where to find a method

Look at what's **before the dot**. That tells you whose docs page to open.

- `Path.of(...)`: the `Path` page.
- `Files.newBufferedReader(...)`: the `Files` page.
- `props.load(...)`: `props` is a variable, so use its type, the `Properties` page.

### Lesson 3: How Java is organised

- **Package**: a folder of related types. `Path` and `Files` are both in `java.nio.file`.
    - `java.nio.file`: Defines **interfaces** and **classes** for the JVM to access files, file attributes, and file systems
- **Class**: a blueprint that describes some data and what can be done with it.
- **Object**: an actual thing made from a blueprint. `new Properties()` makes one.
- **Method**: an action. It can take things in and give something back.

#### `java.nio.file.Path` Breakdown

Root pkg, subpackage, and Interfaces.
- `java`: The **root package** for the core Java standard library.
- `nio`: A **subpackage** standing for New I/O (modern input/output operations)
- `file`: A **subpackage** grouping tools for working with files and directories
- `Path`: The specific **interface** inside that package that represents a file or directory path on your system (see the Oracle Java Path Documentation for its built-in methods).
    - An **interface** is a *contract*: it lists what a type must be able to do, and classes supply the code that does it.

> "Subpackage" only describes the name. Java treats every package as separate, so importing `java.nio.*` does **not** include `java.nio.file`.

Because `Path` is an interface, you **can't** create it with `new Path()`. You *create* one with `Path.of(...)`, which is on `Path` itself. Other classes in the same `java.nio.file` package work with it:

* **`java.nio.file.Paths`** — A utility class with older methods like `Paths.get(...)` (largely replaced by `Path.of(...)` in modern Java).
* **`java.nio.file.Files`** — A utility class with static methods to read, write, copy, or check if a `Path` exists (e.g., `Files.readString(filePath)`).


#### Imports

**Confusion:** "Why do I need to import `Files` in a new import statement if it is in the `Path` interface?"

`Files` isn't inside `Path`. They are neighbours in the same package:

```text
java.nio.file          (package)
├── Path               (interface)
├── Paths              (class)
└── Files              (class)
```

- An import names **one type**, not its whole package. `import java.nio.file.Path;` brings in `Path` and nothing else, so `Files` needs its own line.
- `import java.nio.file.*;` covers every type in that package, but listing them one by one makes it clear what's used.
- An import is a shortcut for the name. Without it, you can still write the full name: `java.nio.file.Files.newBufferedReader(filePath)`.

### Lesson 4: Static or not

- **Static**: call it on the type's name, with no object needed: `Path.of(...)`.
- **Not static**: call it on an object: `props.load(...)`. It has to be a particular object, because `load` fills *that* one (that object, which I custom-made : `Properties props = new Properties();`).

### Lesson 4A Java KeyWords

#### Java Keywords & Static vs. Non-Static Methods

##### 1. Access Modifiers (`public` vs. `private`)
Control which parts of your program can see or access a class, variable, or method.

* **`public`** — Accessible from anywhere in your entire project (other classes and packages).
* **`private`** — Accessible **only** inside the exact class where it is declared.
* **`protected`** — Accessible in the same package, plus subclasses.
* **(no keyword)* * — Java's default, called **package-private**: accessible only to classes in the same package.

Each member has its own access level, so being inside a `public` class doesn't make a method `public`. Variables declared *inside* a method (like `props` and `keys`) can't have an **access modifier**.

**Why does `main` run without `public`?**

`main` is special, because it's where Java starts the program.

* **Before Java 25:** it had to be `public static void main(String[] args)`.
* **Java 25 and later:** `public` is optional, so `static void main(String[] args)` also runs.
* **Best habit:** keep `public`. It works on every Java version, and it's what most tutorials and codebases use.

---

##### 2. Non-Access Modifiers (`final` & `static`)
Control how a class, variable, or method behaves and lives in memory.

* **`final`** — Means "cannot be changed or overridden":
  * **Variable:** Value can only be assigned once (creates a constant).
  * **Method:** Child classes (subclasses) cannot override it.
  * **Class:** No other class can extend (inherit from) it.
* **`static`** — Belongs to the **class itself** rather than any individual object (`new` instance). Only one shared copy exists in memory.

---

##### 3. Return Type (`void`)
* **`void`** — Placed before a method name to show it performs an action (e.g., printing or writing a file) and **returns no value**.

---

##### 4. Static vs. Non-Static Methods

| Feature | `static` Method | Non-Static (Instance) Method |
| :--- | :--- | :--- |
| **Belongs to** | The class itself | A specific object (`new MyClass()`) |
| **How to call** | `ClassName.methodName()` | `objectName.methodName()` |
| **Needs `new` object?** | No | Yes |
| **Access `static` fields?** | Yes | Yes |
| **Access non-static fields?** | **No** (compile error) | Yes |
| **Best used for** | Utility/helper tasks (e.g., `Math.max()`, `Files.readString()`) | Actions using an object's specific data |

###### Code Example
```java
public class LoggerHelper {
    private static final String PREFIX = "[APP] "; // Shared constant
    private String userName;                         // Instance variable

    public LoggerHelper(String userName) {
        this.userName = userName;
    }

    // STATIC: Call via LoggerHelper.printBanner()
    public static void printBanner() {
        System.out.println(PREFIX + "System Ready");
        // Cannot access 'userName' here (no object instance)
    }

    // NON-STATIC: Must create an object first
    public void greetUser() {
        System.out.println(PREFIX + "Hello, " + this.userName);
    }
}
```

###### Full example: static and non-static side by side

Save this as `Dog.java` and run it with `java Dog.java`:

```java
public class Dog {
    private String name; // each Dog object gets its own name

    // Constructor: runs when you write new Dog("...")
    public Dog(String name) {
        this.name = name; // this = the object being made
    }

    // NON-STATIC: needs a particular dog, because it uses that dog's name
    public void bark() {
        System.out.println(name + " says woof!");
    }

    // STATIC: needs no dog, because everything it uses comes in through the ( )
    public static int toHumanYears(int dogYears) {
        return dogYears * 7;
    }

    public static void main(String[] args) {
        // Static: class name before the dot, no object needed
        System.out.println(Dog.toHumanYears(3));

        // Non-static: make the objects first, then put the object before the dot
        Dog rex = new Dog("Rex");
        Dog bella = new Dog("Bella");

        rex.bark();
        bella.bark();

        // Dog.bark(); // won't compile: which dog should bark?
    }
}
```

Output:

```text
21
Rex says woof!
Bella says woof!
```

* **`Dog.toHumanYears(3)` (static):** the answer is the same for every dog, so no object is needed.
* **`rex.bark()` and `bella.bark()` (non-static):** the same method gives different results, because each object has its own `name`.
* **`Dog.bark()` (won't compile):** `Dog` is the blueprint, not a particular dog, so Java doesn't know whose `name` to use.

The same pattern in this project:

| Dog example | Properties Doctor |
| :--- | :--- |
| `Dog.toHumanYears(3)` | `Path.of("...")` |
| `Dog rex = new Dog("Rex");` | `Properties props = new Properties();` |
| `rex.bark()` | `props.load(messages)` |

### Lesson 5: How types connect

One method's output becomes another's input.

```java
Path filePath = Path.of("...");                              // gives a Path
BufferedReader messages = Files.newBufferedReader(filePath); // takes a Path, gives a BufferedReader
props.load(messages);                                        // takes a reader
```

A `Path` says *where* a file is. `Files` *does things* with the file there.

### Check yourself (answer from the code first, then check the docs)

For `Set<String> keys = props.stringPropertyNames();`:

1. Which docs page would you open?
2. Is the method static? How can you tell from the code alone?
3. What would you expect to see in its "Modifier and Type" column?

About imports:

4. `Main.java` uses `String` and `System` without importing them. Which package do they live in, and why might Java treat it differently?

---

## Lecture 3: Troubleshooting `NoSuchFileException` & Loading Resource Files

### Lesson 1: Compile-time vs. runtime errors

- **`javac Main.java` (compile-time):** Checks your Java syntax and translates `.java` code into `.class` bytecode. If no errors print, your code compiled cleanly.
- **`java Main.java` (runtime):** Executes the program (it compiles the file in memory first, so it can show compile errors too). Errors that happen while it runs are **runtime exceptions**, meaning the code is valid Java, but something went wrong while running (like a missing file).

### Lesson 2: Why `NoSuchFileException` happened

- **Relative paths depend on your current working directory:** When Java opens a path like `src/main/resources/messages_en.properties` (without a leading `/`), it starts looking from **whichever folder your terminal is currently inside**.
- **Running from a deep subfolder breaks the path:** Because the terminal was inside `~/GitHub/properties-doctor/src/main/java/io/github/jQueryousGeorge`, Java looked for:

  ```text
  .../io/github/jQueryousGeorge/src/main/resources/messages_en.properties
  ```

  That nested path does not exist, causing `java.nio.file.NoSuchFileException`.
- **Side effect of manual `javac`:** Running `javac Main.java` inside `src/` drops a compiled `Main.class` file directly next to your source code (which Git flags as an untracked file). Maven normally keeps compiled files isolated inside the `target/` folder.

### Lesson 3: How to fix it

#### Step 1: Clean up the stray `.class` file and return to the project root

From the folder that contains `Main.class`:

```bash
rm Main.class
cd ~/GitHub/properties-doctor
```

#### Step 2: Run from the project root

From `~/GitHub/properties-doctor`, the relative path `src/main/resources/...` exists, so running the file from there works:

```bash
java src/main/java/io/github/jQueryousGeorge/Main.java
```

### Lesson 4: Why `getResourceAsStream()` is better than `Files.newBufferedReader()` for bundled files

#### The problem with `"src/main/resources/..."`

`src/main/resources/` is only a **source folder** on your computer while you are writing code.

- When Maven builds your project (`mvn clean compile` or `mvn package`), it copies everything inside `src/main/resources/` into the root of `target/classes/` (and eventually into the root of your final `.jar` file).
- The `src/main/resources/` folder structure **does not exist** in the finished app. If you ship your `.jar` to someone else, `Files.newBufferedReader(Path.of("src/main/resources/..."))` will crash.

#### How the classpath works (`getResourceAsStream`)

Instead of looking on your hard drive's folder tree, Java has a **classpath**: the list of folders and `.jar` files where your compiled `.class` files and bundled resources live (such as `target/classes/`).

Using `Main.class.getResourceAsStream("/messages_en.properties")` tells Java: *"Look inside the compiled classpath root for `messages_en.properties`, no matter what folder the user runs the terminal from."*

- **Leading `/` matters:** Including `/` at the start (`"/messages_en.properties"`) tells Java to search from the **root of `target/classes/`** rather than inside `target/classes/io/github/jQueryousGeorge/`.
- **Returns `null` if missing:** Unlike `Files.newBufferedReader()` (which throws `NoSuchFileException`), `getResourceAsStream()` returns `null` if the file isn't found, so it is good practice to check for `null`.
- **The classpath must include the resources:** IntelliJ sets this up for you. In the terminal, plain `java Main.java` doesn't include `target/classes`, so the result would be `null`. From the project root, run this instead:

  ```bash
  mvn clean compile
  java -cp target/classes io.github.jQueryousGeorge.Main
  ```

#### Example: loading a `.properties` file from the classpath

```java
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ResourceExample {
    public static Properties loadProperties(String fileName) throws IOException {
        Properties props = new Properties();

        // Looks in target/classes/ (or inside the JAR) regardless of terminal location
        try (InputStream input = ResourceExample.class.getResourceAsStream("/" + fileName)) {
            if (input == null) {
                throw new IllegalArgumentException("Resource not found on classpath: " + fileName);
            }
            props.load(input);
        }

        return props;
    }
}
```

#### Quick comparison

| Approach | Looks where? | Works from any folder? | Works inside a `.jar`? |
| :--- | :--- | :--- | :--- |
| `Files.newBufferedReader(Path.of("src/main/resources/..."))` | Hard drive (relative to terminal) | No (only project root) | No |
| `Main.class.getResourceAsStream("/...")` | Classpath (`target/classes/` or `.jar`) | Yes (if the classpath is set) | Yes |

---

## Next step: compare with the French file

In plain English, the check is:

> For each key in the English set, if the French set doesn't contain it, log it as missing.

- Look for a `Set` method that answers "is this item in here?" with true or false.
- Both sets are needed first. A method can do that: give it a file's `Path`, and get back that file's keys.

```java
private static ______ loadKeys(______ filePath) throws IOException {
```

**Question:** What goes in the two blanks, and which part should stay in `main`?

**My answer:** `Set<String>` and `Path`, the loop stays in `main`.

---

## Reference: Maven

### Builds

- Maven automatically bundles everything inside `src/main/resources` into your compiled `target/classes` folder (and final JAR file). Keeping `notes.md` in the **root** prevents personal notes from shipping with your code.

- **Clean builds**: Never put files inside `target/`, because Maven wipes and recreates that folder every time you run a clean build (`mvn clean`).

### `mvn` commands

`mvn build` is not a valid Maven command -- you should instead run `mvn clean compile` (or `mvn clean package`) instead.

Maven uses specific lifecycle phases rather than a generic build command. You can run these directly in iTerm from your `~/GitHub/properties-doctor` directory (or use the Maven wrapper `./mvnw` included in your project):

- `mvn clean compile`: Deletes the target folder, compiles Main.java into `target/classes`, and copies `messages_en.properties` and `messages_fr.properties` there.
- `mvn clean test-compile`: Compiles both your main code and anything inside `src/test/java`.
- `mvn clean package`: Compiles everything, runs any unit tests, and bundles the compiled classes and resources into a .jar file inside `target/`.

> **Tip:** This project has a `.mvn` folder, which means we can also run `./mvnw clean compile` if you ever want to use the project's local Maven wrapper instead of a globally installed `mvn` command.
>
> I tried the above, but had issues. Will investigate.
