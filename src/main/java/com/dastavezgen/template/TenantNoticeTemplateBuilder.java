package com.dastavezgen.template;

import com.dastavezgen.dto.request.TenantNoticeRequest;
import org.springframework.stereotype.Component;

@Component
public class TenantNoticeTemplateBuilder {

    public String build(TenantNoticeRequest request) {

        return """
                SECURITY DEPOSIT REFUND NOTICE

                Date: %s

                To,

                %s
                %s

                Subject: Request for Refund of Security Deposit

                Dear %s,

                I, %s, was your tenant at:

                %s

                The tenancy commenced on %s and ended on %s.

                At the beginning of the tenancy, I paid a security deposit of Rs. %s.

                %s

                I request you to refund my security deposit at the earliest. If the amount is not refunded within a reasonable period, I may be compelled to take appropriate legal action under the applicable laws.

                Yours sincerely,

                %s
                %s
                """.formatted(

                java.time.LocalDate.now(),

                request.getLandlordName(),
                request.getLandlordAddress(),

                request.getLandlordName(),

                request.getTenantName(),

                request.getRentalPropertyAddress(),

                request.getTenancyStartDate(),

                request.getTenancyEndDate(),

                request.getSecurityDepositAmount(),

                request.getNoticeDetails(),

                request.getTenantName(),

                request.getTenantAddress()
        );
    }
}