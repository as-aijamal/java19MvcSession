package peaksoft.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import peaksoft.model.Course;
import peaksoft.repository.CourseRepository;

import java.util.List;

@Repository
@Transactional
public class CourseRepositoryImpl implements CourseRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void saveCourse(Course course) {
        entityManager.persist(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return entityManager.createQuery("select c from Course c",Course.class).getResultList();
    }

    @Override
    public Course getCourseById(Long id) {
        return null;
    }

    @Override
    public void updateCourse(Long id, Course course) {

    }

    @Override
    public void deleteCourse(Long id) {

    }
}
