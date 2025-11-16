package org.example.video_7_entidades_uno_a_uno.Entity.Bidireccional;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "targetas_socios_bidi")
@Getter
@Setter
@NoArgsConstructor
public class TargetaSocioEntityBidi {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;

    @Column(name = "numero",nullable = false,length = 20,unique = true)
    private String numero;

    @Column(name = "miembro_desde",nullable = false)
    private LocalDate miembroDesde;

    @Column(name = "fecha_expiracion",nullable = false)
    private LocalDate fechaExpiracion;

    @Column(name="activa", nullable = false)
    private boolean activa;

    @OneToOne(optional = false)
    private SocioEntityBidi socio;

    public TargetaSocioEntityBidi(
            String numero,
            SocioEntityBidi socio) {
        this.numero = numero;
        this.miembroDesde = LocalDate.now();
        this.fechaExpiracion = LocalDate.now().plusYears(3);
        this.activa = true;
        this.socio = socio;
    }
}
