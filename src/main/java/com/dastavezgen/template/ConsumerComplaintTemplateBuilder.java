package com.dastavezgen.template;

import com.dastavezgen.dto.request.ComplaintRequest;
import org.springframework.stereotype.Component;

@Component
public class ConsumerComplaintTemplateBuilder {

    public String build(ComplaintRequest request) {

        return """
                CONSUMER COMPLAINT

                Date: %s

                To,

                The Consumer Disputes Redressal Commission

                Subject: Complaint against %s

                Respected Sir/Madam,

                I, %s, residing at %s, wish to file a consumer complaint against %s.

                Product/Service:
                %s

                Complaint Details:
                %s

                Relief Sought:
                %s

                I request the Hon'ble Commission to take appropriate action and grant the relief mentioned above.

                Yours faithfully,

                %s
                Email: %s
                Phone: %s
                """.formatted(

                java.time.LocalDate.now(),

                request.getCompanyName(),

                request.getConsumerName(),

                request.getAddress(),

                request.getCompanyName(),

                request.getProductOrService(),

                request.getComplaintDetails(),

                request.getReliefSought(),

                request.getConsumerName(),

                request.getEmail(),

                request.getPhoneNumber()

        );
    }
}