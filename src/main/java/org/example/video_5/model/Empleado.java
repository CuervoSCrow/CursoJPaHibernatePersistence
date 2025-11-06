package org.example.video_5.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Formula;
import org.hibernate.annotations.NaturalId;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "empleados",
        schema = "persistencia",
        uniqueConstraints =
                {@UniqueConstraint(
                        name = "telefono_unique",
                        columnNames = {"telefono"})},
                indexes = {@Index(columnList = "fechaNac",unique = false)}
)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Empleado {
    @Id
//    strategia
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer codigo;

    @Column(name = "nombres",nullable = false,length = 60)
    private String nombres;

    @Column(name = "documento", nullable = false,length = 60)
    @NaturalId
    private String documento;

    @Column(name = "telefono",nullable = false,length = 20)
    private String telefono;

    @Column(name = "fechaNac",nullable = false)
    private LocalDate fechaNac;

//    @Trasient
    @Formula("DATE PART('year',AGE(fechaNac)")
    private int edad;

    @Column(name = "tipo-empleado",nullable = false,columnDefinition = "SMALLINT default 1")
    private int tipo;

    @Column(name = "salario",precision = 10,scale = 2)
    private BigDecimal Salario;

    public Empleado(String nombres,
                    String documento,
                    String telefono,
                    LocalDate fechaNac,
                    int edad,
                    int tipo,
                    BigDecimal salario) {
        this.nombres = nombres;
        this.documento = documento;
        this.telefono = telefono;
        this.fechaNac = fechaNac;
        this.edad = edad;
        this.tipo = tipo;
        Salario = salario;
    }
}
