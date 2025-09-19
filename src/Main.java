public class Main {
    public static void main(String[] args) {
        Library lib = new Library();

        // Create documents
        lib.addUnprotected("pub-001", "Public: Course timetable");
        lib.addProtected("sec-777", "Secret: Exam master answers");
        lib.addProtected("sec-999", "Secret: Salary spreadsheet");

        // Users
        User alice = new User("alice");
        User bob   = new User("bob");

        // Access rules
        AccessControlService acs = AccessControlService.getInstance();
        acs.grant("alice", "sec-777"); // alice can read exam answers
        // bob has no rights

        // Demo
        printHeader("List in library");
        lib.viewAll().forEach((id, doc) ->
                System.out.println(id + " -> " + doc.getClass().getSimpleName()
                        + ", created " + doc.getCreationDate()));

        System.out.println();

        try {
            printHeader("Public doc");
            System.out.println(lib.get("pub-001").getContent(alice)); // anyone

            printHeader("Alice reads sec-777 (allowed)");
            System.out.println(lib.get("sec-777").getContent(alice));

            printHeader("Bob tries sec-777 (DENIED)");
            System.out.println(lib.get("sec-777").getContent(bob));
        } catch (AccessDeniedException e) {
            System.out.println("ACCESS DENIED: " + e.getMessage());
        }

        try {
            printHeader("Bob tries sec-999 (DENIED)");
            System.out.println(lib.get("sec-999").getContent(bob));
        } catch (AccessDeniedException e) {
            System.out.println("ACCESS DENIED: " + e.getMessage());
        }

        // Now grant Bob and try again
        acs.grant("bob", "sec-999");
        try {
            printHeader("Bob reads sec-999 (now allowed)");
            System.out.println(lib.get("sec-999").getContent(bob));
        } catch (AccessDeniedException e) {
            System.out.println("ACCESS DENIED: " + e.getMessage());
        }
    }

    private static void printHeader(String title) {
        System.out.println("\n=== " + title + " ===");
    }
}
