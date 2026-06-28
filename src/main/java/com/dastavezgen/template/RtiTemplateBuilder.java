package com.dastavezgen.template;

import com.dastavezgen.dto.request.RtiRequest;
import org.springframework.stereotype.Component;

@Component
public class RtiTemplateBuilder {
    public String build(RtiRequest request) {

        return """
            Date: %s

            To,

            The Public Information Officer

            %s

            Subject: %s

            Sir/Madam,

            I, %s, residing at %s, respectfully seek the following information under the Right to Information Act, 2005.

            Information Requested:

            %s

            I request you to kindly provide the above information within the time prescribed under the RTI Act.

            Thank you.

            Yours faithfully,

            %s
            """.formatted(

                java.time.LocalDate.now(),

                request.getPublicAuthority(),

                request.getSubject(),

                request.getApplicantName(),

                request.getAddress(),

                request.getInformationRequired(),

                request.getApplicantName()

        );

    }

}