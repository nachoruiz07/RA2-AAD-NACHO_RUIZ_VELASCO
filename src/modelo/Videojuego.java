package modelo;

import java.math.BigDecimal;

public class Videojuego {

    private int id;
    private String titulo;
    private String plataforma;
    private BigDecimal precio;
    private int stock;
    private int idCategoria;

    public Videojuego() {
    }

    public Videojuego(int id, String titulo, String plataforma,
                      BigDecimal precio, int stock, int idCategoria) {

        this.id = id;
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.precio = precio;
        this.stock = stock;
        this.idCategoria = idCategoria;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    @Override
    public String toString() {
        return "Videojuego [id=" + id
                + ", titulo=" + titulo
                + ", plataforma=" + plataforma
                + ", precio=" + precio
                + ", stock=" + stock
                + ", idCategoria=" + idCategoria + "]";
    }
}