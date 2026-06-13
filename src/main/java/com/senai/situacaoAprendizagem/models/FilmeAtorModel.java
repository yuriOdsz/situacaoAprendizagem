package com.senai.situacaoAprendizagem.models;

import jakarta.persistence.*;

@Entity
@Table(name = "FILME_ATOR")
public class FilmeAtorModel {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "filme_id")
    private FilmeModel filmeModel;
    
    @ManyToOne
    @JoinColumn(name = "ator_id")
    private AtorModel atorModel;

    public FilmeAtorModel(){
        
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public FilmeModel getFilmeModel() {
        return filmeModel;
    }

    public void setFilmeModel(FilmeModel filmeModel) {
        this.filmeModel = filmeModel;
    }

    public AtorModel getAtorModel() {
        return atorModel;
    }

    public void setAtorModel(AtorModel atorModel) {
        this.atorModel = atorModel;
    }
    
}
