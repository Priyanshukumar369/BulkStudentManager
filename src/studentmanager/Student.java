package studentmanager;

/**
 * Student.java
 * A simple model (POJO) class representing a student record.
 */
public class Student {

    private int    id;
    private String name;
    private String email;
    private String course;

    // Constructor for creating a new student (no ID yet)
    public Student(String name, String email, String course) {
        this.name   = name;
        this.email  = email;
        this.course = course;
    }

    // Constructor for reading a student from the database (has ID)
    public Student(int id, String name, String email, String course) {
        this.id     = id;
        this.name   = name;
        this.email  = email;
        this.course = course;
    }

    // ─── Getters ──────────────────────────────────────────────────────────────
    public int    getId()     { return id;     }
    public String getName()   { return name;   }
    public String getEmail()  { return email;  }
    public String getCourse() { return course; }

    // ─── Setters ──────────────────────────────────────────────────────────────
    public void setName(String name)     { this.name   = name;   }
    public void setEmail(String email)   { this.email  = email;  }
    public void setCourse(String course) { this.course = course; }

    @Override
    public String toString() {
        return String.format("| %-4d | %-20s | %-25s | %-10s |",
                id, name, email, course);
    }
}
