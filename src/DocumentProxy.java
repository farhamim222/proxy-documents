import java.time.LocalDate;

public class DocumentProxy implements DocumentResource {
    private final Document real; // kept private inside proxy
    private final AccessControlService acs = AccessControlService.getInstance();

    public DocumentProxy(Document real) {
        if (!real.isProtected()) {
            throw new IllegalArgumentException("Proxy should wrap a PROTECTED document");
        }
        this.real = real;
    }

    @Override public String getId() { return real.getId(); }
    @Override public LocalDate getCreationDate() { return real.getCreationDate(); }

    @Override
    public String getContent(User user) throws AccessDeniedException {
        if (acs.isAllowed(real.getId(), user.getUsername())) {
            return real.getContent(user); // delegate
        }
        throw new AccessDeniedException("User '" + user.getUsername() +
                "' is not allowed to access document '" + real.getId() + "'");
    }

    @Override
    public String toString() {
        return "DocumentProxy[" + getId() + "]";
    }
}
