package ra.session08.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session08.model.entity.Enrollment;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByUserId(Long courseId);

}
