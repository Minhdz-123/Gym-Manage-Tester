package com.example.gympool;

import com.example.gympool.entity.Member;
import com.example.gympool.repository.MemberRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Date;
import java.util.Optional;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class MemberServiceIntegrationTest {

    @Autowired
    private MemberRepository memberRepository;

    @MockBean
    private EmailService emailService;

    // Test Case ID: UT_GYM_02
    @Test
    @DisplayName("Kiểm tra đăng ký hội viên thành công, check DB và Rollback")
    public void testRegisterMember_Success_SavedToDatabase() {
        Member newMember = new Member();
        newMember.setEmail("test_" + System.currentTimeMillis() + "@gmail.com");
        newMember.setPassword("pass123");
        newMember.setFullName("Nguyễn Văn A");
        newMember.setDob(new Date());
        newMember.setGender("Nam");
        newMember.setPhone("0987654321");
        newMember.setRole("ROLE_MEMBER");
        newMember.setMembership("VIP_1_YEAR");

        Mockito.when(emailService.sendWelcomeEmail(Mockito.anyString())).thenReturn(true);

        Member savedMember = memberRepository.save(newMember);
        memberRepository.flush();

        Assertions.assertNotNull(savedMember.getId(), "ID hội viên sau khi lưu không được Null");

        Optional<Member> memberInDb = memberRepository.findById(savedMember.getId());
        
        Assertions.assertTrue(memberInDb.isPresent(), "Dữ liệu không tồn tại trong Database!");
        Assertions.assertEquals("Nguyễn Văn A", memberInDb.get().getFullName(), "Sai tên hội viên trong DB");
        Assertions.assertEquals("VIP_1_YEAR", memberInDb.get().getMembership(), "Sai gói tập trong DB");
    }
}
