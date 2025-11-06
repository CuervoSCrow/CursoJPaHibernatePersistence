package org.example.video_5.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.video_5.model.pkey.LineaFacturaPK;

import java.math.BigDecimal;

@Entity
@Table(name="linea_factura_1")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LineaFactura1 {

    @EmbeddedId
    private LineaFacturaPK id;

    @Column(name = "cantidad",nullable = false)
    private int cantidad;

    @Column(name="precio_unitario", nullable = false,precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    @Column(name = "porcentaje_IVA",nullable = false)
    private int porcentajeIVA;

    @Column(name="porcentaje_Descuento",nullable = false)
    private int porcentajeDescuento;
}
