public class Person {
    private String firstName;
    private String lastName;
    private String ID;     // should never change
    private String title;  // Mr, Ms, Dr, etc.
    private int YOB;       // Year of Birth

    public Person(String firstName, String lastName, String ID, String title, int YOB) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.ID = ID;
        this.title = title;
        this.YOB = YOB;
    }

    // Getters
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getID() { return ID; }
    public String getTitle() { return title; }
    public int getYOB() { return YOB; }

    // Converters
    public String toCSV() {
        return firstName + "," + lastName + "," + ID + "," + title + "," + YOB;
    }

    public String toXML() {
        return "<Person><FirstName>" + firstName + "</FirstName><LastName>" + lastName +
                "</LastName><ID>" + ID + "</ID><Title>" + title +
                "</Title><YOB>" + YOB + "</YOB></Person>";
    }

    public String toJSON() {
        return "{ \"FirstName\": \"" + firstName + "\", " +
                "\"LastName\": \"" + lastName + "\", " +
                "\"ID\": \"" + ID + "\", " +
                "\"Title\": \"" + title + "\", " +
                "\"YOB\": " + YOB + " }";
    }
}
