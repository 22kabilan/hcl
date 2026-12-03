import java.util.ArrayList;
import java.util.List;

public class MemoryLab {

    private static int depth = 0;

    private static void recurse() {
        depth++;
        recurse();
    }

    private static void stackOverflowTest() {
        try {
            recurse();
        } catch (StackOverflowError e) {
            System.out.println("StackOverflowError at depth " + depth);
        }
    }

    private static void outOfMemoryTest() {
        List<byte[]> blocks = new ArrayList<>();
        int megabytes = 0;
        try {
            while (true) {
                blocks.add(new byte[1024 * 1024]);
                megabytes++;
            }
        } catch (OutOfMemoryError e) {
            blocks.clear();
            System.out.println("OutOfMemoryError after allocating " + megabytes + " MB");
            System.out.println("Message: " + e.getMessage());
        }
    }

    private static void stringTimingTest() {
        int n = 100_000;

        long start = System.nanoTime();
        String s = "";
        for (int i = 0; i < n; i++) {
            s += "x";
        }
        long concatMs = (System.nanoTime() - start) / 1_000_000;

        start = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append("x");
        }
        String built = sb.toString();
        long builderMs = (System.nanoTime() - start) / 1_000_000;

        System.out.println("Appending 'x' " + n + " times");
        System.out.println("String +=     : " + concatMs + " ms (length " + s.length() + ")");
        System.out.println("StringBuilder : " + builderMs + " ms (length " + built.length() + ")");
    }

    private static void gcTest() {
        List<byte[]> survivors = new ArrayList<>();
        long checksum = 0;
        for (int i = 0; i < 20_000; i++) {
            byte[] temp = new byte[10 * 1024];
            checksum += temp.length;
            if (i % 2_000 == 0) {
                survivors.add(temp);
            }
        }
        System.out.println("Allocated " + (checksum / (1024 * 1024)) + " MB in total, kept "
                + survivors.size() + " arrays alive");
    }

    private static void integerCacheTest() {
        Integer a = 127;
        Integer b = 127;
        Integer c = 128;
        Integer d = 128;
        Integer e = 1000;
        Integer f = 1000;
        System.out.println("127  == 127  : " + (a == b) + "   equals: " + a.equals(b));
        System.out.println("128  == 128  : " + (c == d) + "  equals: " + c.equals(d));
        System.out.println("1000 == 1000 : " + (e == f) + "  equals: " + e.equals(f));
        System.out.println("Integer.valueOf(-128) == Integer.valueOf(-128) : "
                + (Integer.valueOf(-128) == Integer.valueOf(-128)));
        System.out.println("Integer.valueOf(-129) == Integer.valueOf(-129) : "
                + (Integer.valueOf(-129) == Integer.valueOf(-129)));
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java [JVM options] MemoryLab <stack|oom|string|gc|integer>");
            return;
        }
        switch (args[0]) {
            case "stack" -> stackOverflowTest();
            case "oom" -> outOfMemoryTest();
            case "string" -> stringTimingTest();
            case "gc" -> gcTest();
            case "integer" -> integerCacheTest();
            default -> System.out.println("Unknown experiment: " + args[0]);
        }
    }
}
