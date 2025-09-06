package ra.session08.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;
    //id (Long): Mã định danh cho người dùng.
    //username (String): Tên đăng nhập của người dùng.
    //password (String - đã được mã hóa): Mật khẩu của người dùng phải được mã hóa trước khi lưu trữ.
    //role (Role): Vai trò của người dùng, liên kết với class Role.
}
