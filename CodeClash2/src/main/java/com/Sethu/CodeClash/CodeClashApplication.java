package com.Sethu.CodeClash;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Persistence is handled exclusively by HibernateUtil (native Hibernate + hibernate.cfg.xml).
// No spring-boot-starter-data-jpa on the classpath, so there is no DataSource/JPA autoconfig to exclude.
@SpringBootApplication
public class CodeClashApplication {

    public static void main(String[] args) {
        SpringApplication.run(CodeClashApplication.class, args);
    }

}
