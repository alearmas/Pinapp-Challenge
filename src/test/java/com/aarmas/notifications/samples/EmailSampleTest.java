package com.aarmas.notifications.samples;

import com.aarmas.notifications.api.NotificationClient;
import com.aarmas.notifications.fakes.FakeSendGridEmailProvider;
import com.aarmas.notifications.model.EmailNotification;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Email notification samples")
class EmailSampleTest {

    @Test
    void send_email_sample() {
        var client = NotificationClient.builder()
                .registerEmailProvider("sendgrid", new FakeSendGridEmailProvider("SG-KEY"))
                .defaultEmailProvider("sendgrid")
                .build();

        var email = EmailNotification.of(
                "user@mail.com",
                "Welcome",
                "Thanks for joining!"
        );

        var result = client.send(email);
        System.out.println(result);
    }

}
