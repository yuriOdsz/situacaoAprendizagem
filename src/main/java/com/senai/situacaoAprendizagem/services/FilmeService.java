package com.senai.situacaoAprendizagem.services;

import com.senai.situacaoAprendizagem.dtos.FilmeDto;
import com.senai.situacaoAprendizagem.models.FilmeModel;
import com.senai.situacaoAprendizagem.repositories.FilmeRepository;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FilmeService {

    @Autowired
    private FilmeRepository filmeRepository;

    public Optional<FilmeModel> findByNome(String nome) {
        return filmeRepository.findByNome(nome);
    }

    @Transactional
    public List<FilmeDto> listarFilmes() {

        List<FilmeModel> listaFilmeModel = filmeRepository.findAll();

        List<FilmeDto> listaFilmeDto = new ArrayList<>();

        for (FilmeModel filmeModel : listaFilmeModel) {

            FilmeDto filmeResponse = new FilmeDto();

            filmeResponse.setId(filmeModel.getId());
            filmeResponse.setNome(filmeModel.getNome());
            filmeResponse.setClassificacao(filmeModel.getClassificacao());

            listaFilmeDto.add(filmeResponse);

        }

        return listaFilmeDto;

    }

    @Transactional
    public boolean criarFilme(FilmeDto filmeDto) {
        
        Optional<FilmeModel> existeFilme = findByNome(filmeDto.getNome());
        
        if(existeFilme.isPresent()){
            return false;
        }

        FilmeModel filmeNovo = new FilmeModel();

        filmeNovo.setId(filmeDto.getId());
        filmeNovo.setNome(filmeDto.getNome());
        filmeNovo.setClassificacao(filmeDto.getClassificacao());

        filmeRepository.save(filmeNovo);

        return true;
    }

    @Transactional
    public FilmeDto obterFilme(Long id) {

        FilmeDto filmeDto = new FilmeDto();

        Optional<FilmeModel> filmeModel = filmeRepository.findById(id);

        if (filmeModel.isPresent()) {

            filmeDto.setId(filmeModel.get().getId());
            filmeDto.setNome(filmeModel.get().getNome());
            filmeDto.setClassificacao(filmeModel.get().getClassificacao());

        }

        return filmeDto;
    }

    @Transactional
    public boolean alterarFilme(Long id, FilmeDto filmeDto) {

        Optional<FilmeModel> filmeOptional = filmeRepository.findById(id);

        if (filmeOptional.isPresent()) {

            FilmeModel filmeAlt = filmeOptional.get();

            filmeAlt.setId(filmeDto.getId());
            filmeAlt.setNome(filmeDto.getNome());
            filmeAlt.setClassificacao(filmeDto.getClassificacao());

            filmeRepository.save(filmeAlt);

            return true;
        }

        return false;
    }

    @Transactional
    public boolean deletarFilme(Long id) {

        filmeRepository.deleteById(id);

        return true;
    }

}
