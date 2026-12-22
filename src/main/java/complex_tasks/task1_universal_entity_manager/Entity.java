package complex_tasks.task1_universal_entity_manager;

public abstract class Entity {

    private String name;
    private int age;
    private boolean isActive;

    public Entity(String name, int age, boolean isActive) {
        this.name = name;
        this.age = age;
        this.isActive = isActive;
    }

    public Entity(String name, int age) {
        this.name = name;
        this.age = age;
        isActive = true;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean getStatus() {
        return isActive;
    }

    @Override
    public String toString() {
        return "{Name: " + name + ", Age: " + age + ", Status: " + isActive + "}";
    }
}
