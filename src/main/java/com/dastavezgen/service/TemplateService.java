package com.dastavezgen.service;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;

@Service
public class TemplateService {

    public String loadTemplate(String templateName) throws IOException {

        ClassPathResource resource =
                new ClassPathResource("templates/" + templateName);

        return Files.readString(resource.getFile().toPath());

    }

}