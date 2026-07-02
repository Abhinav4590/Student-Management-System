package SchoolManagementSystem;

import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students;

    public StudentManager() {
        students = new ArrayList<>();
    }

    // Add Student
    public boolean addStudent(Student student) {

        if (isDuplicateId(student.getId())) {
            return false;
        }

        students.add(student);
        return true;
    }

    // Delete Student
    public void deleteStudent(int index) {

        if (index >= 0 && index < students.size()) {
            students.remove(index);
        }
    }

    // Update Student
    public void updateStudent(int index, Student student) {

        if (index >= 0 && index < students.size()) {
            students.set(index, student);
        }
    }

    // Get Student List
    public ArrayList<Student> getStudents() {
        return students;
    }

    // Total Students
    public int getTotalStudents() {
        return students.size();
    }

    // Duplicate ID Check
    public boolean isDuplicateId(String id) {

        for (Student s : students) {

            if (s.getId().equalsIgnoreCase(id)) {
                return true;
            }

        }

        return false;
    }

    // Search by keyword across the main identifying fields
    public ArrayList<Student> searchStudent(String keyword) {

        ArrayList<Student> result = new ArrayList<>();

        keyword = keyword.toLowerCase();

        for (Student s : students) {

            if (s.getId().toLowerCase().contains(keyword)
                    || s.getFirstName().toLowerCase().contains(keyword)
                    || s.getSurname().toLowerCase().contains(keyword)
                    || s.getAddress().toLowerCase().contains(keyword)
                    || s.getMobile().toLowerCase().contains(keyword)) {

                result.add(s);

            }

        }

        return result;
    }

}
