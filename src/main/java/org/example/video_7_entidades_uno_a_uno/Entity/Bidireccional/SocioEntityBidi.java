package org.example.video_7_entidades_uno_a_uno.Entity.Bidireccional;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "socios_bidi")
@Getter
@Setter
@NoArgsConstructor
public class SocioEntityBidi {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;

    @Column(name = "nombre",length = 50, nullable = false)
    private String nombre;

    @Column(name = "numero_documento",length = 20, nullable = false,unique = true)
    private String nroDocumento;

    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNac;

    @OneToOne(mappedBy = "socio")
    TargetaSocioEntityBidi targetaSocio;

    public SocioEntityBidi(
            String nombre,
            String nroDocumento,
            LocalDate fechaNac) {
        this.nombre = nombre;
        this.nroDocumento = nroDocumento;
        this.fechaNac = fechaNac;
    }

    @Override
    public String toString() {
        return "SocioEntityBidi{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", nroDocumento='" + nroDocumento + '\'' +
                ", fechaNac=" + fechaNac +
                ", targetaSocio=" + targetaSocio +
                '}';
    }
}
