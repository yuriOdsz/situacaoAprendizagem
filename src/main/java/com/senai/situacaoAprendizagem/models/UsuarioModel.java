package com.senai.situacaoAprendizagem.models;

import jakarta.persistence.*;

@Entity
@Table(name = "USUARIO")
public class UsuarioModel {

    @Id
    @Column(name = "UsuarioId")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "Nome", nullable = false, length = 90)
    private String nome;

    @Column(name = "Email", nullable = false, length = 90)
    private String email;

    @Column(name = "Senha", nullable = false, length = 90)
    private String senha;

    public UsuarioModel() {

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

}
