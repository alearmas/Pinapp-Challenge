package com.aarmas.notifications;

import com.aarmas.notifications.api.ChannelType;
import com.aarmas.notifications.api.SendResult;
import com.aarmas.notifications.api.Status;
import com.aarmas.notifications.core.provider.EmailProvider;
import com.aarmas.notifications.model.EmailNotification;
import com.aarmas.notifications.support.TestClients;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AsyncBatchTest {

    @Test
    void sendBatchAsync_returnsAllResults() {
        EmailProvider emailProvider = mock(EmailProvider.class);
        when(emailProvider.name()).thenReturn("sendgrid");
        when(emailProvider.send(any())).thenReturn(
                SendResult.sent(ChannelType.EMAIL, "sendgrid", "id", Map.of())
        );

        var client = TestClients.emailOnly(emailProvider);

        var batch = List.of(
                EmailNotification.of("a@b.com", "s1", "b1"),
                EmailNotification.of("c@d.com", "s2", "b2")
        );

        var result = client.sendBatchAsync(batch).join();
        assertEquals(2, result.results().size());
        assertTrue(result.results().stream().allMatch(r -> r.status() == Status.SENT));
        verify(emailProvider, times(2)).send(any());
    }

}
