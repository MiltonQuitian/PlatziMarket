package com.platzi.market.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Setter @Getter
@AllArgsConstructor
@NoArgsConstructor


@Entity
@Table(name = "compra")
public class PurchaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_compra")
    private Long id;

    @Column(name = "id_cliente")
    private Long idCliente;

    @Column(name = "id_medio_pago")
    private Long idMedioPago;

    //Cliente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false,
                name = "id_cliente",
                insertable = false,
                updatable = false)
    private ClientEntity cliente;

    private LocalDateTime fecha;

    //Medio de Pago
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_medio_pago",
                insertable = false,
                updatable = false)
    private PaymentMethodEntity medioPago;

    @OneToMany(
            mappedBy = "compra",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<DetailSaleEntity> detalleVentas = new ArrayList<>();

    @Column(length = 300)
    private String comentario;

    private Boolean estado;
}
