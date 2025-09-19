import java.time.LocalDate;

public interface DocumentResource {
    String getId();
    LocalDate getCreationDate();
    String getContent(User user) throws AccessDeniedException; // may throw for protected docs
}
