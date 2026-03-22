import java.util.ArrayList;
import java.util.Scanner;

public class StudentManager {
    private ArrayList<Student> list = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Add
    public void addStudent() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = Double.parseDouble(sc.nextLine());

        Student s = new Student(id, name, marks);
        list.add(s);

    }

    // Display
    public void displayAll() {
        for (Student s : list) {
            s.display();
        }
    }

    // Search
    public Student searchStudent(String id) {
        for (Student s : list) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    // Edit
    public void editStudent() {
        System.out.print("Enter ID to edit: ");
        String id = sc.nextLine();

        Student s = searchStudent(id);
        if (s != null) {
            System.out.print("Enter new name: ");
            s.setName(sc.nextLine());

            System.out.print("Enter new marks: ");
            double marks = Double.parseDouble(sc.nextLine());
            s.setMarks(marks);
        } else {
            System.out.println("Not found!");
        }
    }

    // Delete
    public void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        String id = sc.nextLine();

        Student s = searchStudent(id);
        if (s != null) {
            list.remove(s);
        } else {
            System.out.println("Not found!");
        }
    }

    // Sort (Bubble Sort)
    public void sortStudent() {
        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - i - 1; j++) {
                if (list.get(j).getMarks() > list.get(j + 1).getMarks()) {
                    Student temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }
}
