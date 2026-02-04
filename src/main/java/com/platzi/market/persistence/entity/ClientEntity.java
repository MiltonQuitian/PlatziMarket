package com.platzi.market.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor


@Entity
@Table(name = "cliente")
public class ClientEntity {
    @Id
    private Long id;

    @Column(length = 40)
    private String nombre;

    @Column(length = 100)
    private String apellido;

    private Double celular;

    @Column(length = 80)
    private String direccion;

    @Column(name = "correo_electronico", length = 70)
    private String correo;
}
