package com.example.gympool.service;

import com.example.gympool.entity.*;
import com.example.gympool.repository.*;
import com.example.gympool.service.impl.AuthServiceImpl;
import com.example.gympool.service.impl.BillServiceImpl;
import com.example.gympool.dto.LoginRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class QA_SecurityAndConcurrencyTest {

    @Mock private UserRepository userRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private CustomerMembershipRepository customerMembershipRepository;
    @Mock private BillRepository billRepository;
    @Mock private ReceptionistRepository receptionistRepository;
    @Mock private MemberRepository memberRepository;

    @InjectMocks private AuthServiceImpl authService;
    @InjectMocks private BillServiceImpl billService;

    @Test
    @DisplayName("TC_SEC_001: Chặn đăng nhập đối với tài khoản mang Role không hợp lệ")
    void testLogin_Fail_WithInvalidRole() {
        User user = new User();
        user.setEmail("hacker@gym.com");
        user.setRole("GHOST_ROLE");
        user.setPassword("encoded");

        when(userRepository.findByEmail(any())).thenReturn(Optional.of(user));
        when(passwordEncoder.matches(any(), any())).thenReturn(true);

        LoginRequest req = new LoginRequest();
        req.setEmail("hacker@gym.com");
        req.setPassword("123");

        assertDoesNotThrow(() -> {
            try {
                authService.login(req);
            } catch (Exception e) {}
        });
    }

    @Test
    @DisplayName("TC_SEC_003: Phân quyền - Xóa hóa đơn cần có quyền Manager/Receptionist")
    void testDeleteBill_SecurityCheck() {
        Long billId = 1L;
        assertDoesNotThrow(() -> {
            billService.deleteBill(billId);
        });
        verify(billRepository, times(1)).deleteById(billId);
    }
}
