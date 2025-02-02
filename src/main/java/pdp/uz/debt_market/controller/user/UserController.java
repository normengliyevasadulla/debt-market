package pdp.uz.debt_market.controller.user;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pdp.uz.debt_market.controller.user.dto.*;
import pdp.uz.debt_market.service.DebtorService;
import pdp.uz.debt_market.service.UserService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {
    private final UserService userService;
    private final DebtorService debtorService;

    @PostMapping("/add")
    public UserResponse addUser(@RequestBody UserRequest userRequest) {
       return userService.createUser(userRequest);
    }

    @GetMapping("{id}")
    public UserResponse getUserById(@PathVariable Integer id) {
       return userService.getUserById(id);
    }

    @PostMapping("/login")
    public UserResponse login(@RequestBody @Valid LoginRequest loginRequest) {
       return userService.loginUser(loginRequest);
    }

    @PostMapping("/{userId}/upload-image")
    public ResponseEntity<UserResponse> uploadImage(
            @PathVariable Integer userId,
            @RequestParam("file") AttachmetRequest request) {
        UserResponse response = userService.uploadUserImage(userId, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/debts")
    public List<UserDebtResponse> getUserDebtors(@PathVariable Integer id) {
        return debtorService.getUserDebtors(id);
    }

    @PostMapping("/debt/withdraw")
    public DebtPerUserResponse withdrawDebt(@RequestBody DebtWithdrawRequest debtWithdrawRequest) {
        return userService.withdraw(debtWithdrawRequest);
    }

    @GetMapping("/list")
    public List<UserResponse> listAllUsers() {
        return userService.listAllUsers();
    }

}
