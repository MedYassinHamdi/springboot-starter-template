package com.springbootstartertemplate.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * Demo/template entity — rename to your domain entity and update @Table accordingly.
 */
@Data
@Entity
@Table(name = "item")
@Schema(description = "Generic item entity — replace with your domain entity")
public class Item implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "Unique identifier", example = "1")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true, nullable = false)
    private Long id;

    @Schema(description = "Item code (unique)", example = "ITEM-001")
    @NotBlank(message = "code.mandatory")
    @Size(max = 50, message = "code.too.long")
    @Column(name = "code", unique = true, nullable = false, length = 50)
    private String code;

    @Schema(description = "Item label", example = "My Item")
    @NotBlank(message = "label.mandatory")
    @Size(max = 150, message = "label.too.long")
    @Column(name = "label", nullable = false, length = 150)
    private String label;

    /**
     * Override to return true when this item is referenced by other entities.
     * Used as a deletion guard in ItemServiceImpl.
     */
    @JsonIgnore
    public boolean isReferenced() {
        return false;
    }
}
