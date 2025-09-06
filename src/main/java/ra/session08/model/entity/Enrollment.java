package ra.session08.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "enrollments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
    private LocalDate createdDate;

    //id (Long): Mã định danh cho đăng ký.
    //user (User): Người dùng đã đăng ký khóa học.
    //course (Course): Khóa học mà người dùng đã đăng ký.
    //createdDate (LocalDate): Ngày đăng ký.id (Long): Mã định danh cho đăng ký.
}
