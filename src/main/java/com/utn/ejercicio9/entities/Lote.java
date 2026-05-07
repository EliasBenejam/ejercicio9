package com.utn.ejercicio9.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Lote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer numero;

    private Double superficie;

    @ManyToOne
    @JoinColumn(name = "campo_id")
    private Campo campo;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "suelo_id")
    private Suelo suelo;

    @OneToMany(mappedBy = "lote", cascade = CascadeType.ALL)
    private List<Siembra> siembras = new ArrayList<>();

    public Lote() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Double getSuperficie() {
        return superficie;
    }

    public void setSuperficie(Double superficie) {
        this.superficie = superficie;
    }

    public Campo getCampo() {
        return campo;
    }

    public void setCampo(Campo campo) {
        this.campo = campo;
    }

    public Suelo getSuelo() {
        return suelo;
    }

    public void setSuelo(Suelo suelo) {
        this.suelo = suelo;
    }

    public List<Siembra> getSiembras() {
        return siembras;
    }

    public void setSiembras(List<Siembra> siembras) {
        this.siembras = siembras;
    }
}