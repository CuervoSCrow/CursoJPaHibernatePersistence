package org.example.video_4.model;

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
    //Primera Estrategia========================================================
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//      Segunda Estrategia =====================================================
//    @SequenceGenerator(name="secuencia_empleado",
//            sequenceName = "empleado_secuencia",
//            initialValue = 10,
//            allocationSize = 20)
//    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "secuencia_empleado")
//    Tercera Estrategia ========================================================
//    @TableGenerator(name = "empleado_seq",table = "tabla_secuencias")
//    @GeneratedValue(strategy = GenerationType.TABLE, generator = "empleado_seq")
//    Cuarta Estrategia =========================================================
    @GeneratedValue(strategy = GenerationType.AUTO)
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

    @Column(name = "fechaNac",nullable = false)
    private LocalDate fechaNac;

//    @Transient
    @Formula("DATE_PART('year',AGE(fechaNac))")
    private int edad;

    @Column(name = "tipo-empleado",nullable = false,columnDefinition = "SMALLINT default 1")
    private int tipo;

    @Column(name="salario",precision = 10, scale = 2)
    private BigDecimal salario;

    public int calcularEdad(){
        Period period = Period.between(fechaNac,LocalDate.now());
        return period.getYears();
    }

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
        this.salario = salario;
    }
}
