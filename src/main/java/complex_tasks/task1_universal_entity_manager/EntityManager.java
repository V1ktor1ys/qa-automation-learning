package complex_tasks.task1_universal_entity_manager;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

/**
 * addEntity (Thread-save)
 * removeEntity // removes true when object is removed // (Thread-save)
 * getAll // origin collection is not modifiable // returns copy of origin list
 * filterByAge // list of users within the range
 * filterByName // list of users with the match request
 * filterByActivityStatus // list of users with Active OR Not Active status
 **/

public class EntityManager<T extends Entity> {

    private final CopyOnWriteArrayList<T> entities = new CopyOnWriteArrayList<>();

    public void add(T entity) {
        entities.add(entity);
    }

    public boolean remove(T entity) {
        return entities.remove(entity);
    }

    public List<T> getAll() {
        return List.copyOf(entities);
    }

    public void printAll() {
        entities.forEach(System.out::println);
    }

    public List<T> filterByAge(int firstBoundValue, int secondBoundValue) {
        return entities.stream().filter(entity -> entity.getAge() >= firstBoundValue && entity.getAge()
                <= secondBoundValue).collect(Collectors.toList());
    }

    public List<T> filterByName(String name) {
        return entities.stream().filter(entity -> entity.getName().equals(name)).collect(Collectors.toList());
    }

    public List<T> filterByStatus(boolean status) {
        return entities.stream().filter(entity -> entity.getStatus() == status).collect(Collectors.toList());
    }
}
