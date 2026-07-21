package ioc.session09.patientproject.logging.controller;


import ioc.session09.patientproject.logging.model.Patient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/patients")
@Slf4j
public class PatientController {

    @PostMapping
    public ResponseEntity<String> addPatient(@RequestBody Patient patient) {

        // Yêu cầu 1: Ghi log INFO hiển thị tên bệnh nhân vừa được gửi lên
        log.info("Tiếp nhận yêu cầu thêm bệnh nhân mới: {}", patient.getName());

        // Yêu cầu 2: Ghi log WARN nếu tuổi bệnh nhân lớn hơn 120
        if (patient.getAge() > 120) {
            log.warn("CẢNH BÁO: Bệnh nhân {} có số tuổi bất thường: {} tuổi!", patient.getName(), patient.getAge());
        }

        return ResponseEntity.ok("Thêm bệnh nhân thành công: " + patient.getName());
    }
}