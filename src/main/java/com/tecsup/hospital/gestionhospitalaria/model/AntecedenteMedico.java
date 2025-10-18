package com.tecsup.hospital.gestionhospitalaria.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "antecedente_medico")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AntecedenteMedico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAntecedente;

    @ManyToOne
    @JoinColumn(name = "idHistoria", nullable = false)
    private HistoriaClinica historia;

    @Column(nullable = false, length = 50)
    private String tipo;

    @Column(nullable = false, length = 300)
    private String descripcion;
}
