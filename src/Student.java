public class Student {
    private String firstName;
    private String lastName;
    private String major;

    public Student(String firstName, String lastName, String major) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.major = major;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + major + ")";
    }
}