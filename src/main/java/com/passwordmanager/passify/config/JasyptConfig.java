package com.passwordmanager.passify.config;

import jakarta.validation.Valid;
import org.jasypt.encryption.StringEncryptor;
import org.jasypt.encryption.pbe.PooledPBEStringEncryptor;
import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.jasypt.encryption.pbe.config.SimpleStringPBEConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:application.properties")
public class JasyptConfig {

    @Bean(name = "jasyptEncryptor")
    public StringEncryptor jasyptEncryptorConfig(
            @Value("${encryptor.algorithm}") String algorithm,
            @Value("${encryptor.password}") String password
    ) {
        PooledPBEStringEncryptor encryptor = new PooledPBEStringEncryptor();
        SimpleStringPBEConfig config = new SimpleStringPBEConfig();
        config.setAlgorithm(algorithm);
        config.setPassword(password);
        config.setPoolSize("1");
        encryptor.setConfig(config);
        return encryptor;
    }
}
