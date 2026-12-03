import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

class BadKey {
    private final String code;

    BadKey(String code) {
        this.code = code;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BadKey)) {
            return false;
        }
        return code.equals(((BadKey) o).code);
    }
}

class GoodKey {
    private final String code;

    GoodKey(String code) {
        this.code = code;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GoodKey)) {
            return false;
        }
        return code.equals(((GoodKey) o).code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}

public class HashCodeBugDemo {

    public static void main(String[] args) {
        System.out.println("=== BUG: equals() overridden, hashCode() missing ===");
        BadKey stored = new BadKey("E101");
        BadKey lookup = new BadKey("E101");
        System.out.println("stored.equals(lookup) : " + stored.equals(lookup));

        Map<BadKey, String> badMap = new HashMap<>();
        badMap.put(stored, "Arun");
        System.out.println("badMap.get(lookup)    : " + badMap.get(lookup));
        System.out.println("badMap.containsKey    : " + badMap.containsKey(lookup));

        Set<BadKey> badSet = new HashSet<>();
        badSet.add(new BadKey("E101"));
        badSet.add(new BadKey("E101"));
        System.out.println("badSet size (expected 1): " + badSet.size());

        System.out.println("\n=== FIX: equals() and hashCode() both overridden ===");
        GoodKey goodStored = new GoodKey("E101");
        GoodKey goodLookup = new GoodKey("E101");
        System.out.println("goodStored.equals(goodLookup) : " + goodStored.equals(goodLookup));

        Map<GoodKey, String> goodMap = new HashMap<>();
        goodMap.put(goodStored, "Arun");
        System.out.println("goodMap.get(goodLookup)       : " + goodMap.get(goodLookup));
        System.out.println("goodMap.containsKey           : " + goodMap.containsKey(goodLookup));

        Set<GoodKey> goodSet = new HashSet<>();
        goodSet.add(new GoodKey("E101"));
        goodSet.add(new GoodKey("E101"));
        System.out.println("goodSet size (expected 1)     : " + goodSet.size());
    }
}
