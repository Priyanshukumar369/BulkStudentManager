package studentmanager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JTextArea;

public class StudentDAO {


// ADD STUDENT
public boolean addStudent(Student student) {

    String query =
            "INSERT INTO students(name, email, course) VALUES (?, ?, ?)";

    try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps =
                    conn.prepareStatement(query)
    ) {

        ps.setString(1, student.getName());
        ps.setString(2, student.getEmail());
        ps.setString(3, student.getCourse());

        int rows = ps.executeUpdate();

        return rows > 0;

    } catch(SQLException e) {

        System.out.println(
                "Database error: " + e.getMessage()
        );

        return false;
    }
}

// VIEW ALL STUDENTS
public List<Student> getAllStudents() {

    List<Student> students =
            new ArrayList<>();

    String query =
            "SELECT * FROM students ORDER BY id";

    try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps =
                    conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery()
    ) {

        while(rs.next()) {

            Student student =
                    new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("course")
                    );

            students.add(student);
        }

    } catch(SQLException e) {

        System.out.println(
                "Database error: " + e.getMessage()
        );
    }

    return students;
}

// SEARCH BY ID
public Student getStudentById(int id) {

    String query =
            "SELECT * FROM students WHERE id = ?";

    try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps =
                    conn.prepareStatement(query)
    ) {

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {

            return new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("course")
            );
        }

    } catch(SQLException e) {

        System.out.println(
                "Database error: " + e.getMessage()
        );
    }

    return null;
}

// UPDATE STUDENT
public boolean updateStudent(
        int id,
        String name,
        String email,
        String course
) {

    String query =
            "UPDATE students SET name=?, email=?, course=? WHERE id=?";

    try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps =
                    conn.prepareStatement(query)
    ) {

        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, course);
        ps.setInt(4, id);

        int rows = ps.executeUpdate();

        return rows > 0;

    } catch(SQLException e) {

        System.out.println(
                "Database error: " + e.getMessage()
        );

        return false;
    }
}

// DELETE STUDENT
public boolean deleteStudent(int id) {

    String query =
            "DELETE FROM students WHERE id=?";

    try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps =
                    conn.prepareStatement(query)
    ) {

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        return rows > 0;

    } catch(SQLException e) {

        System.out.println(
                "Database error: " + e.getMessage()
        );

        return false;
    }
}

// BULK INSERT
public int bulkAddStudents(List<Student> students) {

    String query =
            "INSERT INTO students(name, email, course) VALUES (?, ?, ?)";

    int count = 0;

    try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps =
                    conn.prepareStatement(query)
    ) {

        conn.setAutoCommit(false);

        for(Student student : students) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());

            ps.addBatch();
        }

        int[] results = ps.executeBatch();

        conn.commit();

        for(int result : results) {

            if(result > 0) {

                count++;
            }
        }

    } catch(SQLException e) {

        System.out.println(
                "Bulk insert error: " + e.getMessage()
        );
    }

    return count;
}

// GUI VIEW METHOD
public void viewStudents(JTextArea outputArea) {

    String query = "SELECT * FROM students";

    try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps =
                    conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery()
    ) {

        outputArea.setText("");

        outputArea.append(
                "ID\tNAME\tEMAIL\tCOURSE\n"
        );

        outputArea.append(
                "--------------------------------------------------\n"
        );

        while(rs.next()) {

            outputArea.append(
                    rs.getInt("id") + "\t" +
                    rs.getString("name") + "\t" +
                    rs.getString("email") + "\t" +
                    rs.getString("course") + "\n"
            );
        }

    } catch(Exception e) {

        outputArea.append(
                "Database Error: " + e.getMessage()
        );
    }
}


}
