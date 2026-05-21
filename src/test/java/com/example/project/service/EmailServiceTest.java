```java
package com.example.project.service;

import com.example.project.model.Log;
import jakarta.mail.MessagingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @InjectMocks
    private EmailService emailService;

    @BeforeEach
    void setup() {
        emailService = new EmailService(mailSender);
    }

    @Test
    void sendHtmlEmail_NoBcc_SetsFromAndTo() throws MessagingException {
        // Arrange
        String[] to = {"recipient@example.com"};
        String subject = "Test Email";
        String htmlContent = "<html>Test Email</html>";

        // Act
        emailService.sendHtmlEmail(to, new String[0], new String[0], subject, htmlContent);

        // Assert
        verify(mailSender).send(any(MimeMessage.class));
        verify(mailSender).createMimeMessage();
        verify(mailSender).setFrom("configured-username");
        verify(mailSender).setTo(to);
        verify(mailSender).setCc(new String[0]);
        verify(mailSender).setBcc(new String[0]);
        verify(mailSender).setSubject(subject);
        verify(mailSender).setText(htmlContent, true);
    }

    @Test
    void sendHtmlEmail_WithBcc_SetsFromToCcAndBcc() throws MessagingException {
        // Arrange
        String[] to = {"recipient@example.com"};
        String[] cc = {"cc-recipient@example.com"};
        String[] bcc = {"bcc-recipient@example.com"};
        String subject = "Test Email";
        String htmlContent = "<html>Test Email</html>";

        // Act
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        // Assert
        verify(mailSender).send(any(MimeMessage.class));
        verify(mailSender).createMimeMessage();
        verify(mailSender).setFrom("configured-username");
        verify(mailSender).setTo(to);
        verify(mailSender).setCc(cc);
        verify(mailSender).setBcc(bcc);
        verify(mailSender).setSubject(subject);
        verify(mailSender).setText(htmlContent, true);
    }

    @Test
    void sendHtmlEmail_NullTo_ThrowsMessagingException() {
        // Arrange
        String[] to = null;
        String[] cc = new String[0];
        String[] bcc = new String[0];
        String subject = "Test Email";
        String htmlContent = "<html>Test Email</html>";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    void sendHtmlEmail_EmptyTo_ThrowsMessagingException() {
        // Arrange
        String[] to = new String[0];
        String[] cc = new String[0];
        String[] bcc = new String[0];
        String subject = "Test Email";
        String htmlContent = "<html>Test Email</html>";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }
}
```