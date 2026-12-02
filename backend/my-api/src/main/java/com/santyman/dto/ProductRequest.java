package com.santyman.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProductRequest {
    
    @Schema(description = "Nombre del producto", example = "Laptop ACER")
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max=100, message = "El nombre no puede superar los 100 caracteres")
    private String name;


    @Schema(description = "Descripcion del producto")
    @Size(max = 500,message = "La descripcion no puede superar los 500 caracteres")
    private String descripcion;

    @Schema(description = "Cantidad disponible")
    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 0,message = "La cantidad no puede ser negativa")
    private Integer quantity;


    @Schema(description = "El precio del producto")
    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor que cero")
    @Digits(integer = 10,fraction = 2,message = "El precio debe tener maximo 2 decimales")
    private BigDecimal price;


    public ProductRequest() {
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getDescripcion() {
        return descripcion;
    }


    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }


    public Integer getQuantity() {
        return quantity;
    }


    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }


    public BigDecimal getPrice() {
        return price;
    }


    public void setPrice(BigDecimal price) {
        this.price = price;
    }


    
}
