package com.fib.ecny.runenv.enums;

import lombok.Data;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
public class CspProperties {
    private String bucketName;
}
