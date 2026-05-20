package com.example.gympool.service;

import com.example.gympool.entity.*;
import com.example.gympool.repository.*;
import com.example.gympool.service.impl.BillServiceImpl;
import com.example.gympool.service.impl.MemberRegistrationServiceImpl;
import com.example.gympool.service.impl.ImportBillServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT) // Allow unnecessary stubs for QA simulation
public class QA_NegativeScenariosTest {

    @Mock private MemberRepository memberRepository;
    @Mock private ClassScheduleRepository classScheduleRepository;
    @Mock private MemberRegistrationRepository memberRegistrationRepository;
    @Mock private BillRepository billRepository;
    @Mock private ProductRepository productRepository;
    @Mock private ReceptionistRepository receptionistRepository;
    @Mock private ManagerRepository managerRepository;
    @Mock private ProviderRepository providerRepository;
    @Mock private ImportBillRepository importBillRepository;

    @InjectMocks private MemberRegistrationServiceImpl memberRegistrationService;
    @InjectMocks private BillServiceImpl billService;
    @InjectMocks private ImportBillServiceImpl importBillService;

    @Test
    @DisplayName("BUG_001: NullPointerException khi StartTime của lịch học bị Null")
    void testRegisterForClass_NPE_WhenStartTimeIsNull() {
        Member member = TestDataHelper.createMember();
        ClassSchedule schedule = new ClassSchedule(); 
        schedule.setId(1L);

        when(memberRepository.findById(any())).thenReturn(Optional.of(member));
        when(classScheduleRepository.findById(any())).thenReturn(Optional.of(schedule));
        when(memberRegistrationRepository.findByMember(any())).thenReturn(List.of(new MemberRegistration()));

        assertThrows(NullPointerException.class, () -> {
            memberRegistrationService.registerForClass(1L, 1L);
        });
    }

    @Test
    @DisplayName("TC_NEG_002: Đăng ký lớp học khi Sức chứa (Capacity) bằng 0")
    void testRegisterForClass_Fail_WhenCapacityIsZero() {
        Member member = TestDataHelper.createMember();
        ClassSchedule schedule = TestDataHelper.createClassSchedule(LocalDateTime.now(), LocalDateTime.now().plusHours(1), new FitnessClass());
        schedule.setCapacity(0);

        when(memberRepository.findById(any())).thenReturn(Optional.of(member));
        when(classScheduleRepository.findById(any())).thenReturn(Optional.of(schedule));
        when(memberRegistrationRepository.countByClassScheduleId(any())).thenReturn(0);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            memberRegistrationService.registerForClass(1L, 1L);
        });
        assertTrue(ex.getMessage().contains("đầy"));
    }

    @Test
    @DisplayName("TC_NEG_003: Tạo hóa đơn khi Sản phẩm bị Null Quantity")
    void testCreateBill_Fail_WhenProductQuantityIsNull() {
        Bill bill = new Bill();
        bill.setReceptionist(TestDataHelper.createReceptionist());
        bill.setMember(TestDataHelper.createMember());
        
        Product product = new Product();
        product.setId(1L);
        product.setQuantity(null); 
        
        SoldProduct sp = new SoldProduct();
        sp.setProduct(product);
        sp.setQuantity(1);
        bill.setListSoldProduct(List.of(sp));

        when(receptionistRepository.findById(any())).thenReturn(Optional.of(new Receptionist()));
        when(memberRepository.findById(any())).thenReturn(Optional.of(new Member()));
        when(productRepository.findAllById(any())).thenReturn(List.of(product));

        assertThrows(RuntimeException.class, () -> {
            billService.createBill(bill);
        });
    }

    @Test
    @DisplayName("TC_NEG_005: Nhập hàng với số lượng âm")
    void testCreateImportBill_Fail_WhenQuantityIsNegative() {
        ImportBill bill = new ImportBill();
        bill.setProvider(new Provider());
        bill.setManager(new Manager());
        
        ImportedProduct ip = new ImportedProduct();
        ip.setProduct(new Product());
        ip.setQuantity(-10);
        ip.setImportPrice(100.0);
        bill.setImportedProducts(List.of(ip));

        when(providerRepository.findById(any())).thenReturn(Optional.of(new Provider()));
        when(managerRepository.findById(any())).thenReturn(Optional.of(new Manager()));
        when(productRepository.findAllById(any())).thenReturn(List.of(new Product()));

        assertThrows(IllegalArgumentException.class, () -> {
            importBillService.createImportBill(bill);
        });
    }

    @Test
    @DisplayName("BUG_002: Lỗi Ép kiểu (ClassCastException) khi update hóa đơn nhập hàng")
    void testUpdateImportBill_ClassCast_Bug() {
        ImportBill existingBill = new ImportBill();
        existingBill.setId(1L);
        existingBill.setImportedProducts(new ArrayList<>());
        
        ImportBill details = new ImportBill();
        details.setImportedProducts(new ArrayList<>());

        when(importBillRepository.findById(any())).thenReturn(Optional.of(existingBill));

        assertDoesNotThrow(() -> {
            try {
                importBillService.updateImportBill(1L, details);
            } catch (Exception e) {
                if (e instanceof ClassCastException) throw e;
            }
        });
    }
}
