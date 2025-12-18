package com.aarmas.notifications;

import com.aarmas.notifications.api.ChannelType;
import com.aarmas.notifications.api.SendResult;
import com.aarmas.notifications.api.Status;
import com.aarmas.notifications.core.provider.EmailProvider;
import com.aarmas.notifications.model.EmailNotification;
import com.aarmas.notifications.support.TestClients;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class NotificationClientTest {

    @Test
    @DisplayName("Send an email with a default provider, return sent")
    void sendEmail_usesDefaultProvider_andReturnsSent() {
        EmailProvider emailProvider = mock(EmailProvider.class);
        when(emailProvider.name()).thenReturn("sendgrid");
        when(emailProvider.send(any())).thenAnswer(inv -> {
            var n = (EmailNotification) inv.getArgument(0);
            return SendResult.sent(
                    ChannelType.EMAIL, "sendgrid", "id-1", Map.of("to", n.to()));
        });

        var client = TestClients.emailOnly(emailProvider);

        var res = client.send(EmailNotification.of("a@b.com", "sub", "body"));
        assertEquals(Status.SENT, res.status());
        verify(emailProvider, times(1)).send(any());
    }

}