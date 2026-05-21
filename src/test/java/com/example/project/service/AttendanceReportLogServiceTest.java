```java
package com.example.project.service;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.example.project.model.AttendanceReportLog;
import com.example.project.repository.AttendanceReportLogRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AttendanceReportLogServiceTest {

    @Mock
    private AttendanceReportLogRepository repository;

    @InjectMocks
    private AttendanceReportLogService service;

    @BeforeEach
    void setup() {
        service = new AttendanceReportLogService(repository);
    }

    @Test
    void save_LogSavedSuccessfully() {
        // Arrange
        AttendanceReportLog log = new AttendanceReportLog();
        when(repository.save(any(AttendanceReportLog.class))).thenReturn(log);

        // Act
        AttendanceReportLog result = service.save(log);

        // Assert
        assertThat(result).isSameAs(log);
    }

    @Test
    void save_NullLog_ThrowsNullPointerException() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> service.save(null));
    }

    @Test
    void findAll_LogsRetrievedSuccessfully() {
        // Arrange
        when(repository.findAll()).thenReturn(List.of(new AttendanceReportLog()));

        // Act
        List<AttendanceReportLog> result = service.findAll();

        // Assert
        assertThat(result).hasSize(1);
    }

    @Test
    void findAll_EmptyRepository_ReturnsEmptyList() {
        // Arrange
        when(repository.findAll()).thenReturn(List.of());

        // Act
        List<AttendanceReportLog> result = service.findAll();

        // Assert
        assertThat(result).isEmpty();
    }
}
```