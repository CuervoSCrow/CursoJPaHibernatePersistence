package org.example.video_7_entidades_uno_a_uno.Entity.Unidireccional;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "socios")
@Getter
@Setter
@NoArgsConstructor
public class SocioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;

    @Column(name="nombre",length = 50,nullable = false)
    private String nombre;

    @Column(name = "numero_documento",length = 20,nullable = false,unique = true)
    private String nroDocumento;

    @Column(name = "fecha_nacimiento",nullable = false)
    private LocalDate fechaNac;

    @OneToOne(optional = false)
    TargetaSocioEntity targetaSocioEntity;

    public SocioEntity(
            String nombre,
            String nroDocumento,
            LocalDate fechaNac,
            TargetaSocioEntity targetaSocio){
        this.nombre = nombre;
        this.nroDocumento = nroDocumento;
        this.fechaNac = fechaNac;
        this.targetaSocioEntity=targetaSocio;
    }
}
