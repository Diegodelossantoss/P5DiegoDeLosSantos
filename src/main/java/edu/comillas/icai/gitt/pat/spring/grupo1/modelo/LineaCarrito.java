package edu.comillas.icai.gitt.pat.spring.grupo1.modelo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class LineaCarrito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idLinea;
    private int idArticulo;
    private double precioUnitario;
    private int numUnidades;
    private double costeLinea;

    @ManyToOne
    @JoinColumn(name = "idCarrito")
    @JsonIgnore
    private Carrito carrito;

    public LineaCarrito() {}

    public int getIdLinea() { return idLinea; }
    public void setIdLinea(int idLinea) { this.idLinea = idLinea; }
    public int getIdArticulo() { return idArticulo; }
    public void setIdArticulo(int idArticulo) { this.idArticulo = idArticulo; }
    public double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }
    public int getNumUnidades() { return numUnidades; }
    public void setNumUnidades(int numUnidades) { this.numUnidades = numUnidades; }
    public double getCosteLinea() { return costeLinea; }
    public void setCosteLinea(double costeLinea) { this.costeLinea = costeLinea; }
    public Carrito getCarrito() { return carrito; }
    public void setCarrito(Carrito carrito) { this.carrito = carrito; }
}