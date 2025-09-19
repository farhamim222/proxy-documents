import java.time.LocalDate;

public class Document implements DocumentResource {
    private final String id;
    private final LocalDate creationDate;
    private final String content;
    private final boolean protectedDoc;

    public Document(String id, LocalDate creationDate, String content, boolean protectedDoc) {
        this.id = id;
        this.creationDate = creationDate;
        this.content = content;
        this.protectedDoc = protectedDoc;
    }

    public boolean isProtected() { return protectedDoc; }

    @Override public String getId() { return id; }
    @Override public LocalDate getCreationDate() { return creationDate; }

    // IMPORTANT: Real document never does access checks.
    // For protected docs we MUST NOT expose the real object to callers.
    @Override
    public String getContent(User user) {
        return content;
    }

    @Override
    public String toString() {
        return "Document[" + id + ", " + creationDate + (protectedDoc? ", PROTECTED" : ", public") + "]";
    }
}
