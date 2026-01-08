package com.passwordmanager.passify.encrypter;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.jasypt.encryption.StringEncryptor;
import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.springframework.beans.factory.annotation.Qualifier;

@Converter
public class JasyptStringConverter implements AttributeConverter<String, String> { // type of object, and type in db column

    private final StringEncryptor encryptor;

    public JasyptStringConverter(
            @Qualifier("jasyptEncryptor") StringEncryptor encryptor) {
        this.encryptor = encryptor;

    }

    @Override
    public String convertToDatabaseColumn(String data) { // while storing the data in the db
            return data == null ? null : encryptor.encrypt(data);
    }

    @Override
    public String convertToEntityAttribute(String data) {  // while retrieving the data from the db
        return data == null ? null : encryptor.decrypt(data);
    }

}
