public class Treasurer extends Member {

    // Constructor calls parent constructor using 'super'
    public Treasurer(String name, int memberId) {
        super(name, memberId);
    }

    // Override getRole() to return the specific role
    @Override
    public String getRole() {
        return "Treasurer";
    }

    // Override getResponsibility() with Treasurer's duties
    @Override
    public String getResponsibility() {
        return "Manage club finances, budgets and expenses.";
    }
}
