public class Resource implements AutoCloseable {
    private final String name;
    private final boolean failOnClose;

    public Resource(String name) {
        this(name, false);
    }

    public Resource(String name, boolean failOnClose) {
        this.name = name;
        this.failOnClose = failOnClose;
        System.out.println("  Opened  " + name);
    }

    public void use() {
        System.out.println("  Using   " + name);
    }

    @Override
    public void close() {
        System.out.println("  Closed  " + name);
        if (failOnClose) {
            throw new IllegalStateException("close() failed for " + name);
        }
    }
}
