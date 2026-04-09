package com.stadtbild.backend;

import com.stadtbild.backend.dtos.*;
import com.stadtbild.backend.services.ReportService;
import com.stadtbild.backend.services.UserService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class BackendController {

    private final ReportService reportService;
    private final UserService userService;

    public BackendController(ReportService reportService, UserService userService) {
        this.reportService = reportService;
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<UserDTO> login(@RequestBody LoginDetailsDTO loginDetails) {
        UserDTO userDTO = userService.login(loginDetails);

        if(userDTO == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(userDTO);
    }

    @PostMapping("/register")
    public ResponseEntity<UserDTO> register(@RequestBody RegistrationDetailsDTO registrationDetails) {
        try {
            return ResponseEntity.ok(
                userService.register(registrationDetails)
            );
        }
        catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    @GetMapping("/user/{userId}/reports")
    public List<ReportPreviewDTO> getReportsFromUser(@PathVariable int userId){
        return reportService.getReportPreviews(userId);
    }

    @GetMapping("/user/{userId}/reports/{reportId}")
    public ReportDTO getReport(@PathVariable int userId, @PathVariable int reportId) {
        return reportService.getReportDetails(userId, reportId);
    }

    @PostMapping("/reports")
    public void addReport(@RequestBody ReportDTO reportDTO) {
        reportService.createNewReport(reportDTO);
    }
}
