package ra.session08.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.session08.model.dto.userDto.request.CourseRequest;
import ra.session08.model.dto.userDto.response.CourseResponse;
import ra.session08.model.entity.Course;
import ra.session08.repository.CourseRepository;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    //addCourse(Course course): Thêm khóa học mới.
    public CourseResponse addCourse(CourseRequest request) {
        Course newCourse = Course.builder()
                .courseName(request.getCourseName())
                .duration(request.getDuration())
                .description(request.getDescription())
                .build() ;
        try {
           Course savedCourse = courseRepository.save(newCourse);
           return CourseResponse.fromEntity(savedCourse);
        }catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    //updateCourse(Long id, Course course): Cập nhật thông tin khóa học.
    public CourseResponse updateCourse(Long id, CourseRequest request) {
        Course course = courseRepository.findById(id).orElse(null);
        if (course != null) {
            course.setCourseName(request.getCourseName());
            course.setDuration(request.getDuration());
            course.setDescription(request.getDescription());
            Course courseUpdated = courseRepository.save(course);
            return CourseResponse.fromEntity(courseUpdated);
        }else {
            return null;
        }
    }

    //deleteCourse(Long id): Xóa khóa học theo ID.
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    //getAllCourses(Pageable pageable): Lấy danh sách khóa học với phân trang.
    public Page<CourseResponse> getAllCourses(Pageable pageable) {
        return courseRepository.findAll(pageable)
                .map(CourseResponse::fromEntity);
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }
}

