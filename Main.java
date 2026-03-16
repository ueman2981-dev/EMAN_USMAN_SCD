public class Main {
    public static void main(String[] args) {

        Students s1 = new Students();

        s1.name = "Eman";
        s1.roll_no = 101;

        Students s2 = new Students();

        s2.name = "Eman";
        s2.roll_no = 103;

        s1.displayInfo();
        s2.displayInfo();
    }
}
