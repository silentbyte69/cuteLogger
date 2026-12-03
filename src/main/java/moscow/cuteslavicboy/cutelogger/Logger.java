package moscow.cuteslavicboy.cutelogger;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public final class Logger {

    public enum Level {
        DEBUG(0), INFO(1), WARN(2), ERROR(3), OFF(4);
        final int severity;
        Level(int severity) { this.severity = severity; }
    }

    private static final DateTimeFormatter TS =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

    private static volatile Level minLevel = Level.INFO;
    private static volatile PrintStream out = System.out;
    private static volatile PrintStream err = System.err;

    private static final Object WRITE_LOCK = new Object();

    private final String name;

    private Logger(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    // clazz cus i cant use class
    // i hate java
    public static Logger getLogger(Class<?> clazz) {
        return new Logger(Objects.requireNonNull(clazz, "clazz").getSimpleName());
    }

    public static Logger getLogger(String name) {
        return new Logger(name);
    }

    public static void setLevel(Level level) {
        minLevel = Objects.requireNonNull(level, "level");
    }

    public static void setOutput(PrintStream stdout, PrintStream stderr) {
        if (stdout != null) out = stdout;
        if (stderr != null) err = stderr;
    }

    public void debug(String msg) { log(Level.DEBUG, msg, null); }
    public void info(String msg) { log(Level.INFO, msg, null); }
    public void warn(String msg) { log(Level.WARN, msg, null); }
    public void error(String msg) { log(Level.ERROR, msg, null); }

    public void debug(String msg, Throwable t) { log(Level.DEBUG, msg, t); }
    public void info(String msg, Throwable t) { log(Level.INFO, msg, t); }
    public void warn(String msg, Throwable t) { log(Level.WARN, msg, t); }
    public void error(String msg, Throwable t) { log(Level.ERROR, msg, t); }

    public boolean isDebugEnabled() { return Level.DEBUG.severity >= minLevel.severity; }

    private void log(Level level, String msg, Throwable t) {
        final Level currentMin = minLevel;
        if (level == Level.OFF || level.severity < currentMin.severity) return;

        final PrintStream stream = (level.severity >= Level.WARN.severity) ? err : out;

        StringBuilder sb = new StringBuilder(256)
                .append(LocalDateTime.now().format(TS))
                .append(" ")
                .append(level.name())
                .append(" [")
                .append(Thread.currentThread().getName())
                .append("] ")
                .append(name)
                .append(" - ")
                .append(msg);

        if (t != null) {
            sb.append(System.lineSeparator());
            StringWriter sw = new StringWriter(256);
            try (PrintWriter pw = new PrintWriter(sw)) {
                t.printStackTrace(pw);
            }
            sb.append(sw);
        } else {
            sb.append('\n');
        }

        synchronized (WRITE_LOCK) {
            stream.print(sb);
            stream.flush();
        }
    }

    public static void main(String[] args) {
        System.out.println("Sir, this is a library, not a standalone app.");
    }
}