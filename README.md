# cuteLogger

A lightweight, zero-dependency, thread-safe logging library for Java. Because setting up SLF4J + Logback for a small project is overkill, and Java is painful enough already.


## ✨ Features

* **Zero Dependencies** – Pure standard Java (`java.time`, `java.io`). Just drop it in and go.
* **Thread-Safe** – Synchronized output writing prevents interleaved log lines across threads.
* **Clean Formatting** – Includes millisecond timestamps, log level, thread name, logger name, and full stack traces.

## Installation

CuteLogger is available via JitPack.

### Gradle (Groovy)

Add JitPack to your `settings.gradle` (or root `build.gradle`):
```groovy
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}
```

Add the dependency to your `build.gradle`:
```groovy
dependencies {
    implementation 'com.github.silentbyte69:cuteLogger:Tag'
}
```

### Gradle (Kotlin DSL)

Add JitPack to your `settings.gradle.kts`:
```kotlin
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        maven("https://jitpack.io")
    }
}
```

Add the dependency to your `build.gradle.kts`:
```kotlin
dependencies {
    implementation("com.github.silentbyte69:cuteLogger:Tag")
}
```

### Maven

Add the JitPack repository to your `pom.xml`:
```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>
```

Add the dependency:
```xml
<dependency>
    <groupId>com.github.silentbyte69</groupId>
    <artifactId>cuteLogger</artifactId>
    <version>Tag</version>
</dependency>
```

## 📖 Usage

### Basic Logging

```java
import moscow.cuteslavicboy.cutelogger.Logger;

public class Main {
    private static final Logger log = Logger.getLogger(Main.class);

    public static void main(String[] args) {
        log.info("Application started!");
        log.warn("Something looks a little suspicious...");
        log.error("Oh shit, everything is on fire.");
    }
}
```

**Output:**
```text
2026-12-03 06:34:12.104 INFO [main] Main - Application started!
2026-12-03 06:34:12.106 WARN [main] Main - Something looks a little suspicious...
2026-12-03 06:34:12.106 ERROR [main] Main - Oh shit, everything is on fire.
```


### Logging Exceptions

Pass any `Throwable` as the second argument to print the full stack trace:

```java
try {
    int result = 10 / 0;
} catch (ArithmeticException e) {
    log.error("Math is hard", e);
}
```

*(Math is actually hard.)*

### Changing Log Levels

The default log level is `INFO`. Available levels in order of severity: `DEBUG`, `INFO`, `WARN`, `ERROR`, `OFF`.

```java
// Enable debug logs
Logger.setLevel(Logger.Level.DEBUG);
log.debug("Now you can see me!");

// Guard expensive debug message construction
if (log.isDebugEnabled()) {
    log.debug("Expensive state: " + computeHeavyDebugString());
}

// Silence all logs
Logger.setLevel(Logger.Level.OFF);
```

### Custom Output Streams

You can redirect standard and error logs to custom `PrintStream` instances (e.g., logging to a file):

```java
PrintStream fileOut = new PrintStream("app.log");
PrintStream fileErr = new PrintStream("error.log");

Logger.setOutput(fileOut, fileErr);
```
*(Passing `null` for either parameter keeps the current stream unchanged.)*

### Custom Logger Names

If you don't want to bind a logger to a `Class<?>`, you can pass a custom `String`:

```java
Logger customLog = Logger.getLogger("DatabaseWorker");
customLog.info("Connected to database.");
```

## 🛠️ Requirements

* **Java 8** or higher.