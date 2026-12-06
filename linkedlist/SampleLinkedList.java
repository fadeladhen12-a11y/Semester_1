
import java.util.LinkedList;

public class SampleLinkedList {
    public static void main(String[] args) {

        LinkedList<String> students = new LinkedList<String>();

        students.add("Arwa");
        students.add("Maryam");
        students.add("Yusuf");
        students.add("Joseph");
        students.add("Neva");

        System.out.println(students.get(2));
        System.out.println(students.size());

        for (String name : students) {
            System.out.println(name);
        }

        students.remove(3);

        for (String name : students) {
            System.out.println(name);
        }

        students.set(3, "Dalia");

        for (String name : students) {
            System.out.println(name);
        }

        students.clear();
        System.out.println(students.size());
    }
}