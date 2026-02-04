package com.platzi.market.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "producto")
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_categoria")
    private Long idCategoria;

    @Column(length = 45)
    private String nombre;

    //Categoria
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false,
            name = "id_categoria",
            insertable = false,
            updatable = false
    )
    private CategoryEntity categoria;

    @Column(name = "codigo_barras", length = 150)
    private String codigoBarras;

    @Column(name = "precio_venta", precision = 16, scale = 2)
    private BigDecimal precioVenta;

    @Column(name = "cantidad_stock", nullable = false)
    private Long cantidadStock;

    private Boolean estado;
}
