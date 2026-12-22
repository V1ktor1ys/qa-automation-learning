package complex_tasks;

import complex_tasks.task1_universal_entity_manager.EntityManager;
import complex_tasks.task1_universal_entity_manager.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * TEST CASES:
 *
 * Добавление элементов:
 *      добавить 1 элемент в пустой менеджер // 0 1
 *      добавить 1 элемент в НЕ пустой менеджер // 2 3
 *      добавить 1 элемент несколькими потоками (проверка интеграции)
 **/

public class Task1_EntityManagerTest {
    @Test
    public void addEntityTest() {

        EntityManager<Student> manager = new EntityManager<>();

        int initialSize = manager.getAll().size();

        Student expectedStudent = new Student("AAA", 25, true);
        Student expectedStudentNewObject = new Student("AAA", 25, true);

        manager.add(expectedStudent);

        // добавить элемент
        // ожидание 1: он содержится в финальном списке
        // ожидание 2: то, что было добавлено, равно тому что мы передали
        // ожидание 3: добавлен 1 элемент

        // ожидание 1
        assertTrue(manager.getAll().contains(expectedStudent));

        // ожидание 2
        Student actualStudent = manager.getAll().getFirst();

        // сравнение как объект
        assertEquals(expectedStudent.hashCode(), actualStudent.hashCode());
//        assertEquals(expectedStudentNewObject, actualStudent);

        // сравнить по полям
        assertEquals(expectedStudent.getAge(), actualStudent.getAge());
        assertEquals(expectedStudent.getName(), actualStudent.getName());
        assertEquals(expectedStudent.getStatus(), actualStudent.getStatus());

        // ожидание 3
        assertEquals(initialSize + 1, manager.getAll().size());
    }
}
