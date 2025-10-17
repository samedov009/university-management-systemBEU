package repositories;

import models.Course;

/**
 * Course repository
 */
public class CourseRepository extends GenericRepository<Course> {

    public CourseRepository() {
        super(Course::getId);
    }
}
