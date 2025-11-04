package org.example.video_3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Formula;
import org.hibernate.annotations.NaturalId;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;

@Entity
@Table(name="empleados",
        schema = "persistencia",
        uniqueConstraints =
                {@UniqueConstraint(
                                  name="telefono_unique",
                                  columnNames = {"telefono"})},
                indexes={@Index(columnList = "fechaNac",unique = true)}
)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Empleado {
    @Id
    private Integer codigo;

    @Column(name="nombres",
            nullable = false,
            length = 60)
    private String nombres;

    @Column(name = "documento",nullable = false,length = 60)
    @NaturalId
    private String documento;
    @Column(name = "telefono",nullable = false,length = 20)
    private String telefono;
    @Column(name="fechaNac",nullable = false)
    private LocalDate fechaNac;
//    @Transient
    @Formula("DATE_PART('year',AGE(fechaNac))")
    private int edad;
    @Column(name="tipo_empleado",nullable = false,columnDefinition = "SMALLINT default 1")
    private int tipo;
    @Column(name="salario",precision = 10,scale = 2)
    private BigDecimal salario;

    public int calcularEdad(){
        Period period = Period.between(fechaNac,LocalDate.now());
        return period.getYears();
    }
}
