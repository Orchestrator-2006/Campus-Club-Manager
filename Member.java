public class Member {

    // Encapsulated fields (private so they can only be accessed via getters)
    private String name;
    private int memberId;

    // Parameterized constructor using 'this' to initialize fields
    public Member(String name, int memberId) {
        this.name = name;
        this.memberId = memberId;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for memberId
    public int getMemberId() {
        return memberId;
    }

    // Default role method (overridden by subclasses)
    public String getRole() {
        return "Member";
    }

    // Default responsibility method (overridden by subclasses)
    public String getResponsibility() {
        return "Participate in club activities.";
    }
}
