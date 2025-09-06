package ra.session08.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.session08.model.dto.userDto.request.CourseRequest;
import ra.session08.model.dto.userDto.response.CourseResponse;
import ra.session08.model.entity.Course;
import ra.session08.service.CourseService;

import java.util.List;

@RestController
@RequestMapping("/admin/courses")
public class CourseController {
    @Autowired
    private CourseService courseService;

    //GET /admin/courses: Lấy danh sách khóa học.
    @GetMapping
    public ResponseEntity<?> getAllCourses(Pageable pageable) {
        return ResponseEntity.ok(courseService.getAllCourses(pageable));
    }
    //POST /admin/courses/add: Thêm khóa học mới.
    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody CourseRequest request) {
        CourseResponse response = courseService.addCourse(request);
        if (response != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }else {
            return ResponseEntity.badRequest().body("Course not added");
        }
    }
    //PUT /admin/courses/edit/{id}: Cập nhật thông tin khóa học.
    @PutMapping("/edit/{id}")
    public ResponseEntity<?> updateCourse(
            @PathVariable Long id,
            @RequestBody CourseRequest request) {
        CourseResponse courseUpdate = courseService.updateCourse(id,request);
        if (courseUpdate != null) {
            return ResponseEntity.ok(courseUpdate);
        }
        return ResponseEntity.badRequest().body("Course not updated");
    }
    //DELETE /admin/courses/delete/{id}: Xóa khóa học.
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.ok().body("Course deleted");
    }
}
