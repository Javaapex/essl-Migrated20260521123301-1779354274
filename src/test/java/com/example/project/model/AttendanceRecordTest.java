```java
package com.example.project.model;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.example.project.model.AttendanceRecord;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AttendanceRecordTest {

    @Mock
    private AttendanceRecord attendanceRecord;

    @BeforeEach
    void setup() {
        attendanceRecord = new AttendanceRecord();
    }

    @Test
    void testGetUserId() {
        String userId = "testUser";
        attendanceRecord.setUserId(userId);
        assertThat(attendanceRecord.getUserId()).isEqualTo(userId);
    }

    @Test
    void testSetUserId() {
        String userId = "testUser";
        attendanceRecord.setUserId(userId);
        assertThat(attendanceRecord.getUserId()).isEqualTo(userId);
    }

    @Test
    void testGetUserName() {
        String userName = "testName";
        attendanceRecord.setUserName(userName);
        assertThat(attendanceRecord.getUserName()).isEqualTo(userName);
    }

    @Test
    void testSetUserName() {
        String userName = "testName";
        attendanceRecord.setUserName(userName);
        assertThat(attendanceRecord.getUserName()).isEqualTo(userName);
    }

    @Test
    void testGetDate() {
        LocalDate date = LocalDate.now();
        attendanceRecord.setDate(date);
        assertThat(attendanceRecord.getDate()).isEqualTo(date);
    }

    @Test
    void testSetDate() {
        LocalDate date = LocalDate.now();
        attendanceRecord.setDate(date);
        assertThat(attendanceRecord.getDate()).isEqualTo(date);
    }

    @Test
    void testGetInTime() {
        LocalDateTime inTime = LocalDateTime.now();
        attendanceRecord.setInTime(inTime);
        assertThat(attendanceRecord.getInTime()).isEqualTo(inTime);
    }

    @Test
    void testSetInTime() {
        LocalDateTime inTime = LocalDateTime.now();
        attendanceRecord.setInTime(inTime);
        assertThat(attendanceRecord.getInTime()).isEqualTo(inTime);
    }

    @Test
    void testGetOutTime() {
        LocalDateTime outTime = LocalDateTime.now();
        attendanceRecord.setOutTime(outTime);
        assertThat(attendanceRecord.getOutTime()).isEqualTo(outTime);
    }

    @Test
    void testSetOutTime() {
        LocalDateTime outTime = LocalDateTime.now();
        attendanceRecord.setOutTime(outTime);
        assertThat(attendanceRecord.getOutTime()).isEqualTo(outTime);
    }

    @Test
    void testGetDuration() {
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.plusHours(1).plusMinutes(30);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);
        assertThat(attendanceRecord.getDuration()).isEqualTo("1h 30m");
    }

    @Test
    void testUpdateDuration() {
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.plusHours(1).plusMinutes(30);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);
        attendanceRecord.updateDuration();
        assertThat(attendanceRecord.getDuration()).isEqualTo("1h 30m");
    }

    @Test
    void testUpdateDurationNullInTime() {
        LocalDateTime outTime = LocalDateTime.now();
        attendanceRecord.setOutTime(outTime);
        attendanceRecord.updateDuration();
        assertThat(attendanceRecord.getDuration()).isNull();
    }

    @Test
    void testUpdateDurationNullOutTime() {
        LocalDateTime inTime = LocalDateTime.now();
        attendanceRecord.setInTime(inTime);
        attendanceRecord.updateDuration();
        assertThat(attendanceRecord.getDuration()).isNull();
    }

    @Test
    void testUpdateDurationNullBoth() {
        attendanceRecord.updateDuration();
        assertThat(attendanceRecord.getDuration()).isNull();
    }

    @Test
    void testUpdateDurationException() {
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.plusHours(1).plusMinutes(30);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);
        when(Duration.between(inTime, outTime)).thenThrow(new ArithmeticException());
        assertThrows(ArithmeticException.class, () -> attendanceRecord.updateDuration());
    }
}
```