package ra.session08.model.dto.userDto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ra.session08.model.entity.Course;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CourseResponse {
    private Long id;
    private String courseName;
    private Integer duration;
    private String description;

    // convert từ entity sang response
    public static CourseResponse fromEntity(Course course) {
        return CourseResponse.builder()
                .id(course.getId())
                .courseName(course.getCourseName())
                .duration(course.getDuration())
                .description(course.getDescription())
                .build();
    }
}
