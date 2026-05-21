```java
package com.example.project.controller;

import com.example.project.model.AttendanceRecord;
import com.example.project.model.AttendanceSoapData;
import com.example.project.model.AttendanceReportLog;
import com.example.project.service.AttendanceService;
import com.example.project.service.EmailService;
import com.example.project.service.WeeklyAttendanceReportService;
import com.example.project.service.AttendanceReportLogService;
import com.example.project.soap.SoapClient;
import com.example.project.soap.SoapParser;
import jakarta.xml.soap.SOAPMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceControllerTest {

    @Mock
    private AttendanceService attendanceService;

    @Mock
    private SoapClient soapClient;

    @Mock
    private EmailService emailService;

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceReportLogService reportLogService;

    @InjectMocks
    private AttendanceController attendanceController;

    @BeforeEach
    public void setup() {
        when(soapClient.callSoap(any(), any())).thenReturn(mock(SOAPMessage.class));
    }

    @Test
    public void testFetchAttendance() throws Exception {
        // Arrange
        String date = "2022-01-01";
        when(soapClient.callSoap(date, date)).thenReturn(mock(SOAPMessage.class));
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());

        // Act
        List<AttendanceRecord> records = attendanceController.fetchAttendance(date);

        // Assert
        assertEquals(0, records.size());
        verify(soapClient).callSoap(date, date);
        verify(attendanceService).processSoapData(any());
    }

    @Test
    public void testFetchAttendanceNullDate() throws Exception {
        // Arrange
        when(soapClient.callSoap(any(), any())).thenReturn(mock(SOAPMessage.class));
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());

        // Act
        List<AttendanceRecord> records = attendanceController.fetchAttendance(null);

        // Assert
        assertEquals(0, records.size());
        verify(soapClient).callSoap(LocalDate.now().toString(), LocalDate.now().toString());
        verify(attendanceService).processSoapData(any());
    }

    @Test
    public void testGetAttendanceDaily() {
        // Arrange
        String date = "2022-01-01";
        when(soapClient.callSoap(date, date)).thenReturn(mock(SOAPMessage.class));
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());

        // Act
        ResponseEntity<Map<String, Object>> response = attendanceController.getAttendance(date, "daily");

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(0, ((Map<String, Object>) response.getBody()).get("summary"));
        assertEquals(0, ((List<AttendanceRecord>) ((Map<String, Object>) response.getBody()).get("records")).size());
    }

    @Test
    public void testGetAttendanceWeekly() {
        // Arrange
        String date = "2022-01-01";
        when(soapClient.callSoap(any(), any())).thenReturn(mock(SOAPMessage.class));
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(LocalDate.of(2022, 1, 3));
        when(weeklyReportService.getWeekEnd(any())).thenReturn(LocalDate.of(2022, 1, 9));

        // Act
        ResponseEntity<Map<String, Object>> response = attendanceController.getAttendance(date, "weekly");

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(0, ((Map<String, Object>) response.getBody()).get("summary"));
        assertEquals(0, ((List<AttendanceRecord>) ((Map<String, Object>) response.getBody()).get("records")).size());
    }

    @Test
    public void testSendEmail() {
        // Arrange
        EmailRequest req = new EmailRequest();
        req.to = new ArrayList<>();
        req.to.add("test@example.com");
        req.cc = new ArrayList<>();
        req.subject = "Test Email";
        req.htmlBody = "Test Email Body";

        // Act
        ResponseEntity<Map<String, Object>> response = attendanceController.sendEmail(req);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, ((Map<String, Object>) response.getBody()).get("success"));
    }

    @Test
    public void testSendEmailInvalidTo() {
        // Arrange
        EmailRequest req = new EmailRequest();
        req.to = new ArrayList<>();

        // Act and Assert
        assertThrows(Exception.class, () -> attendanceController.sendEmail(req));
    }

    @Test
    public void testGetHistory() {
        // Arrange
        when(reportLogService.findAll()).thenReturn(new ArrayList<>());

        // Act
        ResponseEntity<List<HistoryEntry>> response = attendanceController.getHistory();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(0, ((List<HistoryEntry>) response.getBody()).size());
    }
}
```