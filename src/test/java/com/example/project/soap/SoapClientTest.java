```java
package com.example.project.soap;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPPart;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

@ExtendWith(MockitoExtension.class)
public class SoapClientTest {

    @Mock
    private SOAPConnectionFactory soapConnectionFactory;

    @Mock
    private SOAPConnection soapConnection;

    @Mock
    private MessageFactory messageFactory;

    @InjectMocks
    private SoapClient soapClient;

    @BeforeEach
    public void setup() throws Exception {
        when(soapConnectionFactory.newInstance()).thenReturn(soapConnectionFactory);
        when(soapConnectionFactory.createConnection()).thenReturn(soapConnection);
        when(messageFactory.newInstance()).thenReturn(messageFactory);
    }

    @Test
    public void testCallSoapValidDates() throws Exception {
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        SOAPMessage expectedResponse = createMockSoapResponse();
        when(soapConnection.call(any(SOAPMessage.class), anyString())).thenReturn(expectedResponse);

        SOAPMessage actualResponse = soapClient.callSoap(fromDate, toDate);

        assertEquals(expectedResponse, actualResponse);
    }

    @Test
    public void testCallSoapNullFromDate() {
        String fromDate = null;
        String toDate = "2022-01-31";

        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testCallSoapNullToDate() {
        String fromDate = "2022-01-01";
        String toDate = null;

        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testBuildRequestValidDates() throws Exception {
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        SOAPMessage expectedMessage = createMockSoapMessage();
        when(messageFactory.createMessage()).thenReturn(expectedMessage);

        SOAPMessage actualMessage = soapClient.buildRequest(fromDate, toDate);

        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    public void testBuildRequestNullFromDate() {
        String fromDate = null;
        String toDate = "2022-01-31";

        assertThrows(Exception.class, () -> soapClient.buildRequest(fromDate, toDate));
    }

    @Test
    public void testBuildRequestNullToDate() {
        String fromDate = "2022-01-01";
        String toDate = null;

        assertThrows(Exception.class, () -> soapClient.buildRequest(fromDate, toDate));
    }

    private SOAPMessage createMockSoapResponse() throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        SOAPMessage message = MessageFactory.newInstance().createMessage();
        message.writeTo(bos);
        return message;
    }

    private SOAPMessage createMockSoapMessage() throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        SOAPMessage message = MessageFactory.newInstance().createMessage();
        message.writeTo(bos);
        return message;
    }
}
```