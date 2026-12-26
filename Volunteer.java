public class Volunteer extends Member {

    // Constructor calls parent constructor using 'super'
    public Volunteer(String name, int memberId) {
        super(name, memberId);
    }

    // Override getRole() to return the specific role
    @Override
    public String getRole() {
        return "Volunteer";
    }

    // Override getResponsibility() with Volunteer's duties
    @Override
    public String getResponsibility() {
        return "Assist in events and support club activities.";
    }
}
