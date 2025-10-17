package repositories;

import models.Student;

/**
 * Student repository
 */
public class StudentRepository extends GenericRepository<Student> {

    public StudentRepository() {
        super(Student::getId); // GenericRepository üçün idExtractor təyin olunur
    }
}

