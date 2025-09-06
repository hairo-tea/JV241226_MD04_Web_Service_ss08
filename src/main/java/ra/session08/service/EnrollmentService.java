package ra.session08.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.session08.model.entity.Course;
import ra.session08.model.entity.Enrollment;
import ra.session08.model.entity.User;
import ra.session08.repository.EnrollmentRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class EnrollmentService {
    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private CourseService courseService;

    // registerCourse(User user, Long courseId): Cho học viên đăng ký khóa học.
    public Enrollment registerCourse (User user, Long courseId){
        Course course = courseService.getCourseById(courseId);
        if (course == null) {
           return null;
        }else {
            Enrollment enrollment = new Enrollment();
            enrollment.setUser(user);
            enrollment.setCourse(course);
            enrollment.setCreatedDate(LocalDate.now());
            return enrollmentRepository.save(enrollment);
        }
    }
    //getRegisteredCourses: Lấy về danh sách khóa học mà người dùng đã đăng ký
    public List<Enrollment> getRegisterCourses (Long courseId){
        return enrollmentRepository.findByUserId(courseId);

    }

}
