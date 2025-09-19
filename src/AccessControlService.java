import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/** Singleton ACL store of (username, docId) pairs */
public class AccessControlService {
    private static final AccessControlService INSTANCE = new AccessControlService();
    private final Set<Pair> allowed = new HashSet<>();

    private AccessControlService() {}

    public static AccessControlService getInstance() { return INSTANCE; }

    public void grant(String username, String docId) {
        allowed.add(new Pair(username, docId));
    }
    public void revoke(String username, String docId) {
        allowed.remove(new Pair(username, docId));
    }
    public boolean isAllowed(String docId, String username) {
        return allowed.contains(new Pair(username, docId));
    }

    private record Pair(String user, String doc) {
        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Pair p)) return false;
            return Objects.equals(user, p.user) && Objects.equals(doc, p.doc);
        }
        @Override public int hashCode() { return Objects.hash(user, doc); }
    }
}
