package complex_tasks.task1_universal_entity_manager;

public class Student extends Entity {

    public Student(String name, int age, boolean isActive) {
        super(name, age, isActive);
    }

    public Student(String name, int age) {
        super(name, age);
    }
}
