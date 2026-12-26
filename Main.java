public class Main {

    public static void main(String[] args) {
        // Create objects of President, Treasurer, and Volunteer
        // Store them in a Member array to demonstrate runtime polymorphism
        Member[] members = {
            new President("Aarav Sharma", 101),
            new Treasurer("Priya Verma", 102),
            new Volunteer("Rohan Mehta", 103),
            new Volunteer("Sneha Nair", 104)
        };

        System.out.println("============================================================");
        System.out.println("                  CAMPUS CLUB MANAGER");
        System.out.println("============================================================");

        // Loop through the Member array; Java resolves getRole() and
        // getResponsibility() at runtime based on each object's actual type
        for (Member member : members) {
            System.out.println("Member ID      : " + member.getMemberId());
            System.out.println("Name           : " + member.getName());
            System.out.println("Role           : " + member.getRole());
            System.out.println("Responsibility : " + member.getResponsibility());
            System.out.println("------------------------------------------------------------");
        }

        System.out.println("Total Members  : " + members.length);
        System.out.println("============================================================");
    }
}
