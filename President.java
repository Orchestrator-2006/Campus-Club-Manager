public class President extends Member {

    // Constructor calls parent constructor using 'super'
    public President(String name, int memberId) {
        super(name, memberId);
    }

    // Override getRole() to return the specific role
    @Override
    public String getRole() {
        return "President";
    }

    // Override getResponsibility() with President's duties
    @Override
    public String getResponsibility() {
        return "Lead the club, manage activities and organize events.";
    }
}
