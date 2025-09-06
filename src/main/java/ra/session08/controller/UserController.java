package ra.session08.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ra.session08.model.dto.userDto.request.PasswordUpdateRequest;
import ra.session08.model.entity.Enrollment;
import ra.session08.model.entity.User;
import ra.session08.security.UserPrincipal;
import ra.session08.service.EnrollmentService;
import ra.session08.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private EnrollmentService enrollmentService;

    //POST /user/enrollments/register: Cho học viên đăng ký khóa học.
    @PostMapping("/enrollments/register")
    public ResponseEntity<?> registerUser(@RequestParam Long courseId,
                                          @AuthenticationPrincipal UserPrincipal userPrincipal) {

        Enrollment enrollment = enrollmentService.registerCourse(userPrincipal.getUser(), courseId);
        if (enrollment == null) {
            return new ResponseEntity<>("Course not registed", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(enrollment, HttpStatus.CREATED);
    }

    //PUT /user/updatePassword: Sửa đổi mật khẩu.
    @PutMapping("/updatePassword")
    public ResponseEntity<?> updatePassword(
            @RequestBody PasswordUpdateRequest request,
            @AuthenticationPrincipal UserPrincipal userPrincipal
    ) {
        String result = userService.updatePassword(userPrincipal.getUser(), request.getOldPassword(),
                request.getNewPassword(), request.getConfirmPassword());
        if("Password updated successfully".equals(result)) {
            return ResponseEntity.ok(result);
        }else {
            return ResponseEntity.badRequest().body(result);
        }
    }

    //GET /user/myCourses: Lấy danh sách các khóa học đã đăng ký.
    @GetMapping("/myCourse")
    public ResponseEntity<?> getMyCourse(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        List<Enrollment> enrollments = enrollmentService.getRegisterCourses(userPrincipal.getUser().getId());
        return new ResponseEntity<>(enrollments, HttpStatus.OK);

    }

}
