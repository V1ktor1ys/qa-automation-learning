package complex_tasks.task1_universal_entity_manager;

public class Task1 {
    static void main(String[] args) {

        EntityManager<Student> students = new EntityManager<>();

        Student student1 = new Student("AAA", 25, true);
        Student student2 = new Student("BBB", 35, false);
        Student student3 = new Student("CCC", 15, true);
        Student student4 = new Student("AAA", 90, false);

        students.add(student1);
        students.add(student2);
        students.add(student3);
        students.add(student4);

        System.out.println("All Entities using getAll(): " + students.getAll());

        System.out.println("Sorted Entities by Age: " + students.filterByAge(11, 70));

        System.out.println("Sorted Entities by Name: " + students.filterByName("AAA"));

        System.out.println("Sorted Entities by Status (Active): " + students.filterByStatus(true));
        System.out.println("Sorted Entities by Status (Inactive): " + students.filterByStatus(false));

        System.out.println("Remove Entity: " + students.remove(student1));
        System.out.println("All Entities using getAll(): " + students.getAll());

        System.out.println("Remove Entity: " + students.remove(student1));
        System.out.println("All Entities using getAll(): " + students.getAll());
    }
}
