package com.passwordmanager.passify.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@MappedSuperclass
@Data
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    Long id;

    @Column
    String name;

    @Column(
            nullable = false
    )
    LocalDateTime createdOn;

    @Column(
            nullable = false
    )
    LocalDateTime updatedOn;

    @PrePersist
    private void createdOn(){
        this.createdOn = this.updatedOn = LocalDateTime.now();
    }

    @PreUpdate
    private void updatedOn(){
        this.updatedOn = LocalDateTime.now();
    }

}
