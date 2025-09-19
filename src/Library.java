import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * Stores available documents:
 *  - Unprotected: stores the real Document.
 *  - Protected:  stores ONLY the Proxy (so callers can't touch the real doc).
 */
public class Library {
    private final Map<String, DocumentResource> byId = new HashMap<>();

    public void addUnprotected(String id, String content) {
        Document doc = new Document(id, LocalDate.now(), content, false);
        byId.put(id, doc);
    }

    /** Factory that builds a real protected Document + its Proxy, stores the PROXY. */
    public void addProtected(String id, String content) {
        Document realProtected = new Document(id, LocalDate.now(), content, true);
        DocumentProxy proxy = new DocumentProxy(realProtected);
        byId.put(id, proxy);
    }

    public DocumentResource get(String id) {
        return byId.get(id);
    }

    public Map<String, DocumentResource> viewAll() {
        return Map.copyOf(byId);
    }
}
