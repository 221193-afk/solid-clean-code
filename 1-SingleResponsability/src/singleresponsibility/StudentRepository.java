package singleresponsibility;

import java.util.List;

public class StudentRepository {

    private static FakeStorage<Student> storage;

    public StudentRepository() {
        storage = new FakeStorage<>();
        initData();
    }

    private void initData() {
        storage.add(new Student(1, "Pepito Pérez", List.of(3.0, 4.5)));
        storage.add(new Student(2, "Mariana Lopera", List.of(4.0, 5.0)));
        storage.add(new Student(3, "José Molina", List.of(2.0, 3.0)));
    }
    
    public List<Student> getAll() {
        return storage.getAll();
    }

    void export() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}
