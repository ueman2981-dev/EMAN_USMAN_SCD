public class Students {

    private String name;
    private int roll_no;

    Students(String n, int r) {
        this.name = n;
        this.roll_no = r;
    }

    public void displayInfo() {
        System.out.println("Student Name is: " + name);
        System.out.println("Student Roll_Number: " + roll_no);

        System.out.println("---------------------------");
    }
}
