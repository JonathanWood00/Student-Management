import java.util.ArrayList;

public class StudentManagement {
    
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        
        students.add(new Student(105, "Spider-Man", "20 Ingram Street, Queens"));
        students.add(new Student(102, "Batman", "1007 Mountain Drive, Gotham"));
        students.add(new Student(108, "Wonder Woman", "Themyscira Island"));
        students.add(new Student(101, "Superman", "344 Clinton Street, Metropolis"));
        students.add(new Student(107, "Iron Man", "10880 Malibu Point"));
        students.add(new Student(103, "Black Widow", "Red Room Academy, Russia"));
        students.add(new Student(110, "Thor", "Asgard Palace"));
        students.add(new Student(104, "Captain America", "569 Leaman Place, Brooklyn"));
        students.add(new Student(109, "Black Panther", "Wakanda Royal Palace"));
        students.add(new Student(106, "Hulk", "Dayton, Ohio"));
        
        System.out.println("Original List:");
        System.out.println("=".repeat(70));
        displayStudents(students);
        
        System.out.println("\n\nSorting by Roll Number...");
        SelectionSort.sort(students, new RollNoComparator());
        System.out.println("=".repeat(70));
        displayStudents(students);
        
        System.out.println("\n\nSorting by Name...");
        SelectionSort.sort(students, new NameComparator());
        System.out.println("=".repeat(70));
        displayStudents(students);
    }
    
    private static void displayStudents(ArrayList<Student> students) {
        for (Student student : students) {
            System.out.println(student);
        }
    }
}