package strategies.export;

import models.Student;
import java.util.List;

/**
 * CSV formatında export edir
 */
public class CSVExportStrategy implements IExportStrategy {

    @Override
    public String export(List<Student> students) {
        StringBuilder sb = new StringBuilder();
        sb.append("ID,FirstName,LastName,Email,Major,Semester,GPA,Credits,Status\n");
        for (Student s : students) {
            sb.append(String.format("%s,%s,%s,%s,%s,%d,%.2f,%d,%s\n",
                    s.getId(),
                    s.getFirstName(),
                    s.getLastName(),
                    s.getEmail(),
                    s.getMajor(),
                    s.getSemester(),
                    s.getGpa(),
                    s.getTotalCredits(),
                    s.getStatus()));
        }
        return sb.toString();
    }
}
