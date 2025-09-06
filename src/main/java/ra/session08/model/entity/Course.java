package ra.session08.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "course")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "course_name")
    private String courseName;
    private Integer duration;
    private String description;


    //id (Long): Mã định danh cho khóa học.
    //courseName (String): Tên khóa học.
    //duration (Integer): Thời gian khóa học (đơn vị: giờ).
    //description (String): Mô tả về khóa học.
}
