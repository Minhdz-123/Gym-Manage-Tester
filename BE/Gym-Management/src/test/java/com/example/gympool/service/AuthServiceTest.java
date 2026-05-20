package com.example.gympool.service;

import com.example.gympool.dto.LoginRequest;
import com.example.gympool.dto.LoginResponse;
import com.example.gympool.dto.RegisterRequest;
import com.example.gympool.entity.*;
import com.example.gympool.repository.*;
import com.example.gympool.security.JwtTokenProvider;
import com.example.gympool.service.impl.AuthServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Date;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {

    @Mock private UserRepository userRepository;
    @Mock private MemberRepository memberRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private JwtTokenProvider jwtTokenProvider;
    @Mock private TeacherRepository teacherRepository;
    @Mock private ReceptionistRepository receptionistRepository;
    @Mock private RefreshTokenService refreshTokenService;
    @Mock private ManagerRepository managerRepository;
    @Mock private PTRepository ptRepository;
    @Mock private CustomerMembershipRepository customerMembershipRepository;

    @InjectMocks
    private AuthServiceImpl authService;

    // --- LOGIN TESTS ---

    // ==================== HAPPY CASE: LOGIN ====================
    @Test
    @DisplayName("TC01: Login thành công với quyền MANAGER (Happy Case)")
    public void testLogin_Success_ManagerRole() {
        // [Arrange] Chuẩn bị dữ liệu giả lập cho User có quyền Admin
        LoginRequest request = new LoginRequest();
        request.setEmail("admin@gmail.com");
        request.setPassword("123456");

        User mockUser = new User();
        mockUser.setId(1L);
        mockUser.setEmail("admin@gmail.com");
        mockUser.setPassword("encodedPassword");
        mockUser.setRole("MANAGER");

        RefreshToken mockRefreshToken = new RefreshToken();
        mockRefreshToken.setToken("dummy-refresh-token");

        // [Mocking] Định nghĩa hành vi mong đợi của các Repository và Security Provider
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(mockUser));
        when(passwordEncoder.matches("123456", "encodedPassword")).thenReturn(true);
        when(jwtTokenProvider.generateToken(anyString(), anyString(), Mockito.anyLong())).thenReturn("dummy-access-token");
        when(refreshTokenService.createRefreshToken(1L)).thenReturn(mockRefreshToken);

        // [Act] Thực hiện gọi hàm Login trong Service
        LoginResponse response = authService.login(request);

        // [Assert] Kiểm tra kết quả trả về có đúng Access Token và Role không (Verification)
        Assertions.assertNotNull(response);
        Assertions.assertEquals("dummy-access-token", response.getAccessToken());
        Assertions.assertEquals("MANAGER", response.getUser().getRole());
    }

    @Test
    @DisplayName("TC02: Login thất bại do sai mật khẩu")
    public void testLogin_Failed_WrongPassword() {
        // Arrange
        LoginRequest request = new LoginRequest();
        request.setEmail("user@gmail.com");
        request.setPassword("wrongpass");

        User mockUser = new User();
        mockUser.setEmail("user@gmail.com");
        mockUser.setPassword("encodedPassword");

        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(mockUser));
        when(passwordEncoder.matches("wrongpass", "encodedPassword")).thenReturn(false);

        // Act & Assert
        RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> {
            authService.login(request);
        });
        Assertions.assertEquals("Invalid password", exception.getMessage());
    }

    @Test
    @DisplayName("TC03: Login thất bại do thẻ Member hết hạn")
    public void testLogin_Failed_MemberExpired() {
        // Arrange
        LoginRequest request = new LoginRequest();
        request.setEmail("member@gmail.com");
        request.setPassword("123456");

        User mockUser = new User();
        mockUser.setId(2L);
        mockUser.setEmail("member@gmail.com");
        mockUser.setPassword("encodedPassword");
        mockUser.setRole("MEMBER");

        CustomerMembership mockMembership = new CustomerMembership();
        mockMembership.setStatus("Expired");

        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(mockUser));
        when(passwordEncoder.matches("123456", "encodedPassword")).thenReturn(true);
        when(customerMembershipRepository.findByMemberEmail(anyString())).thenReturn(Optional.of(mockMembership));

        // Act & Assert
        RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> {
            authService.login(request);
        });
        Assertions.assertEquals("Your membership has expired. Please renew to login.", exception.getMessage());
    }

    // --- REGISTER TESTS ---

    @Test
    @DisplayName("TC04: Register Member thất bại do trùng Email")
    public void testRegister_Failed_EmailExists() {
        // Arrange
        RegisterRequest request = new RegisterRequest();
        request.setEmail("exist@gmail.com");

        when(memberRepository.findByEmail(anyString())).thenReturn(Optional.of(new Member()));

        // Act & Assert
        RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> {
            authService.register(request);
        });
        Assertions.assertEquals("Email already taken", exception.getMessage());
    }

    @Test
    @DisplayName("TC05: Register Employee thành công cho TEACHER")
    public void testRegisterEmployee_Success_Teacher() {
        // Arrange
        RegisterRequest request = new RegisterRequest();
        request.setEmail("teacher@gmail.com");
        request.setPassword("123456");
        request.setFullName("Giáo Viên A");
        request.setRole("TEACHER");

        when(teacherRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPass");

        // Act
        authService.registerEmployee(request);

        // Assert
        verify(teacherRepository, times(1)).save(any(Teacher.class));
    }
}
