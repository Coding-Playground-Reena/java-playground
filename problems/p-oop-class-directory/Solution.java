import java.util.ArrayList;
import java.util.Comparator;

class Student {
    String id;
    String name;
    String phone;

    Student(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }
}

class ClassDirectory {
    private String className;
    private ArrayList<Student> students = new ArrayList<>();

    ClassDirectory(String className) {
        this.className = className;
    }

    void addStudent(String id, String name, String phone) {
        if (findById(id) == null) students.add(new Student(id, name, phone));
    }

    Student findById(String id) {
        for (Student s : students) if (s.id.equals(id)) return s;
        return null;
    }

    int count() {
        return students.size();
    }

    String listAll() {
        ArrayList<Student> sorted = new ArrayList<>(students);
        sorted.sort(Comparator.comparing(s -> s.name));
        StringBuilder sb = new StringBuilder();
        for (Student s : sorted) {
            if (sb.length() > 0) sb.append("\n");
            sb.append(s.id).append(' ').append(s.name).append(' ').append(s.phone);
        }
        return sb.toString();
    }
}
