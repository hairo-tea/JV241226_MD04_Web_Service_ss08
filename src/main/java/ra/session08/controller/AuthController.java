package ra.session08.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.session08.model.dto.userDto.request.LoginRequest;
import ra.session08.model.dto.userDto.request.RegisterRequest;
import ra.session08.model.dto.userDto.response.UserLoginResponse;
import ra.session08.model.dto.userDto.response.UserResponse;
import ra.session08.model.entity.User;
import ra.session08.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserService userService;

    //POST /auth/register để xử lý đăng ký tài khoản cho người dùng
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        UserResponse user = userService.register(request);
        if (user == null) {
            return ResponseEntity.badRequest().body("Invalid username or password");
        }else {
            return ResponseEntity.status(HttpStatus.CREATED).body(user);
        }
    }
    @PostMapping("/login")
    public ResponseEntity<?> login (@RequestBody LoginRequest request) {
        UserLoginResponse response = userService.login(request);
        if (response  == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
        }else {
            return ResponseEntity.ok(response);
        }
    }
}
