package com.utn.ejercicio9.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Campo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private Double hectareasTotales;

    @ManyToOne
    @JoinColumn(name = "productor_id")
    private Productor productor;

    @OneToMany(mappedBy = "campo", cascade = CascadeType.ALL)
    private List<Lote> lotes = new ArrayList<>();

    public Campo() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getHectareasTotales() {
        return hectareasTotales;
    }

    public void setHectareasTotales(Double hectareasTotales) {
        this.hectareasTotales = hectareasTotales;
    }

    public Productor getProductor() {
        return productor;
    }

    public void setProductor(Productor productor) {
        this.productor = productor;
    }

    public List<Lote> getLotes() {
        return lotes;
    }

    public void setLotes(List<Lote> lotes) {
        this.lotes = lotes;
    }
}