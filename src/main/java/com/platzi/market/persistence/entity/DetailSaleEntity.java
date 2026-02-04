package com.platzi.market.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "detalle_compra")
public class DetailSaleEntity {
    //Clave Primaria Compuesta
    @EmbeddedId
    private DetailSalePK id;

    //Compra
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idCompra")
    @JoinColumn(name = "id_compra",
                nullable = false,
                updatable = false,
                insertable = false)
    private PurchaseEntity compra;

    //Producto
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto",
                nullable = false,
                updatable = false,
                insertable = false)
    private ProductEntity producto;

    private Integer cantidad;

    @Column(precision = 16, scale = 2)
    private BigDecimal total;

    private Boolean estado;
}
