package com.senai.situacaoAprendizagem.models;

import jakarta.persistence.*;

@Entity
@Table(name = "ATOR")
public class AtorModel {

    @Id
    @Column(name = "AtorId")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "Nome", nullable = false, length = 90)
    private String nome;

    public AtorModel() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

}
