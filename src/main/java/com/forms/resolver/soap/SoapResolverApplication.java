package com.forms.resolver.soap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * SOAP Resolver Service Application
 * Resolves SOAP-based domain fields from upstream systems
 */
@SpringBootApplication
public class SoapResolverApplication {

    public static void main(String[] args) {
        SpringApplication.run(SoapResolverApplication.class, args);
    }
}
