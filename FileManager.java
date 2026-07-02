package SchoolManagementSystem;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME = "students.dat";

    // Save Student List
    public static void saveStudents(ArrayList<Student> students) {

        try {

            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream(FILE_NAME));

            out.writeObject(students);

            out.close();

        } catch (Exception e) {

            System.out.println("Error Saving Data!");

        }

    }

    // Load Student List
    @SuppressWarnings("unchecked")
    public static ArrayList<Student> loadStudents() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try {

            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(FILE_NAME));

            ArrayList<Student> students =
                    (ArrayList<Student>) in.readObject();

            in.close();

            return students;

        } catch (Exception e) {

            System.out.println("Error Loading Data!");

            return new ArrayList<>();

        }

    }

}