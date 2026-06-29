package ra.edu.hnk24cntt2_hoangminhquang_006.exception;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserRegistrationService userService;

    public UserController(UserRegistrationService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody UserRequest request) {
        // Không cần try-catch. Nếu có exception, GlobalExceptionHandler sẽ tự động xử lý.
        User newUser = userService.registerUser(request);
        return ResponseEntity.ok(newUser);
    }
}
