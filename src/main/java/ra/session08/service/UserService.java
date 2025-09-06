package ra.session08.service;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ra.session08.model.dto.userDto.request.LoginRequest;
import ra.session08.model.dto.userDto.request.RegisterRequest;
import ra.session08.model.dto.userDto.response.UserLoginResponse;
import ra.session08.model.dto.userDto.response.UserResponse;
import ra.session08.model.entity.Role;
import ra.session08.model.entity.User;
import ra.session08.repository.UserRepository;
import ra.session08.security.jwt.JWTProvider;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private RoleService roleService;
    @Autowired
    private JWTProvider jwtProvider;

    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public UserResponse register(RegisterRequest request) {
        User userExists = userRepository.findByUsername(request.getUsername());
        if (userExists != null) {
            return null;
        } else {
            Role roleUser = roleService.findByRoleName("USER");
            if (roleUser == null) {
                throw new RuntimeException("Role not found");
            }
            User newUser = new User();
            newUser.setUsername(request.getUsername());
            newUser.setPassword(passwordEncoder.encode(request.getPassword()));
            newUser.setRole(roleUser);
            try {
                userRepository.save(newUser);
                return UserResponse.fromEntity(newUser);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public UserLoginResponse login(LoginRequest request) {
        try {
            User userLogin = userRepository.findByUsername(request.getUsername());
            if (userLogin != null && passwordEncoder.matches(request.getPassword(), userLogin.getPassword())) {
                return UserLoginResponse.builder()
                        .username(userLogin.getUsername())
                        .accessToken(jwtProvider.generateToken(userLogin.getUsername()))
                        .build();
            } else {
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    //UpdatePassword(User user, String oldPassword ,String newPassword ,String confirmPassword ):
    // Sửa đổi mật khẩu người dùng với thông tin mật khẩu cũ ,
    // mật khẩu mới và xác nhận lại mật khẩu mới
    public String updatePassword(User user, String oldPassword, String newPassword, String confirmPassword) {
        if (passwordEncoder.matches(oldPassword, user.getPassword())
                && newPassword.equals(confirmPassword)) {
            user.setPassword(passwordEncoder.encode(newPassword));
            userRepository.save(user);
            return "Changed password successfully";

        } else {
            return "Password does not match";
        }
    }
}
