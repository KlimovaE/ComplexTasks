package task1;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class EntityManager <T extends Entity> {
    private CopyOnWriteArrayList<T> entityList;

    public EntityManager() {
        entityList = new CopyOnWriteArrayList<>();
    }

    public void addElement(T element) {
        if(element == null) {
            throw new IllegalArgumentException("Значение добавляемого объекта не может быть null");
        }
        entityList.add(element);
    }

    public boolean removeElement(T element) {
        if(element == null) {
            throw new IllegalArgumentException("Значение удаляемого объекта не может быть null");
        }

        return entityList.remove(element);

    }

    public List<T> getAllElements() {
        if(entityList == null) {
            throw new IllegalArgumentException("Значение списка не может быть null");
        }

        return List.copyOf((entityList));
    }

    public List<T> filterByName(String name) {
        return entityList.stream()
                .filter(user -> user.getName().equals(name))
                .toList();
    }

    public List<T> filterByAge(int minAge, int maxAge) {
        return entityList.stream()
                .filter(user -> user.getAge()>=minAge && user.getAge() <= maxAge)
                .toList();
    }

    public List<T> filterByActive(boolean isActive) {
        return entityList.stream()
                .filter(user -> user.isActive() == isActive)
                .toList();
    }
}
