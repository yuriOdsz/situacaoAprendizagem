package com.senai.situacaoAprendizagem.dtos;

public class FilmeAtorDto {

    private Long filmeAtorId;
    private String filmeNome;
    private String atorNome;

    public FilmeAtorDto() {

    }

    public Long getFilmeAtorId() {
        return filmeAtorId;
    }

    public void setFilmeAtorId(Long filmeAtorId) {
        this.filmeAtorId = filmeAtorId;
    }

    public String getFilmeNome() {
        return filmeNome;
    }

    public void setFilmeNome(String filmeNome) {
        this.filmeNome = filmeNome;
    }

    public String getAtorNome() {
        return atorNome;
    }

    public void setAtorNome(String atorNome) {
        this.atorNome = atorNome;
    }

}
