// Name: Afadu Francis Kwabena
// Student Id: 22482450
//Question number: 3

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public String getRole() { return "Intern"; }
}