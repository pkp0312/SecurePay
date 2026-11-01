package com.securepay.accounts.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@MappedSuperclass 
@Getter @Setter @ToString 
public class BaseEntity {

    @Column(name="created_at",updatable = false)
    private LocalDateTime createdAt;

    @Column(name="createdBy", updatable = false)
    private String createdBy;

    @Column(name="updatedAt",insertable = false)
    private LocalDateTime updatedAt;

    @Column(name="updatedBy",insertable = false)
    private String updatedBy;
}
