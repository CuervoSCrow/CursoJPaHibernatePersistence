package org.example.video_7_entidades_uno_a_uno.Entity.MismaId;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "socios_misma_id")
@Getter
@Setter
@NoArgsConstructor
public class SocioEntityMismaId {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;

    @Column(name = "nombre",length = 50,nullable = false)
    private String nombre;

    @Column(name = "numero_documento",length = 20,unique = true,nullable = false)
    private String nroDocumento;

    @Column(name = "fecha_nacimiento",nullable = false)
    private LocalDate fechaNac;

    public SocioEntityMismaId(
            String nombre,
            String nroDocumento,
            LocalDate fechaNac) {
        this.nombre = nombre;
        this.nroDocumento = nroDocumento;
        this.fechaNac = fechaNac;
    }
}
