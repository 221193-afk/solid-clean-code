package    singleresponsibility;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class StudentExport {

    /**
     * Export a list of students to a CSV file named "Students.csv" using UTF-16 encoding.
     */
    public void export(List<Student> students) {
        StringBuilder sb = new StringBuilder();

        sb.append("Id;Fullname;Grades\n");

        for (Student student : students) {
            sb.append(student.getId())
              .append(";")
              .append(student.getFullname())
              .append(";")
              .append(
                  student.getGrades()
                         .stream()
                         .map(String::valueOf)
                         .reduce((a, b) -> a + "|" + b)
                         .orElse("")
              )
              .append("\n");
        }

        try {
            Files.write(
                Path.of("Students.csv"),
                sb.toString().getBytes(StandardCharsets.UTF_16)
            );
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
