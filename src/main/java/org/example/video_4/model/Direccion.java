package org.example.video_4.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="direcciones")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Direccion {
    @Id
//    Tercer Estrategia ======================================================
//    @TableGenerator(name = "direccion_seq", table = "tabla_secuencias")
//    @GeneratedValue(strategy = GenerationType.TABLE,generator = "direccion_seq")
//    Cuarta Estrategia ======================================================
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "direccion",nullable = false,length = 200)
    private String direccion;

    @Column(name = "ciudad",nullable = false,length = 20)
    private String ciudad;

    @Column(name = "pais",nullable = false,length = 30)
    private String pais;

    public Direccion(String pais, String ciudad, String direccion) {
        this.pais = pais;
        this.ciudad = ciudad;
        this.direccion = direccion;
    }
}
