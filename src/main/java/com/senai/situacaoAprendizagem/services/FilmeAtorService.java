package com.senai.situacaoAprendizagem.services;

import com.senai.situacaoAprendizagem.dtos.FilmeAtorDto;
import com.senai.situacaoAprendizagem.models.*;
import com.senai.situacaoAprendizagem.repositories.*;
import jakarta.transaction.Transactional;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FilmeAtorService {

    @Autowired
    private FilmeAtorRepository filmeAtorRepository;

    @Autowired
    private AtorRepository atorRepository;

    @Autowired
    private FilmeRepository filmeRepository;

    public List<FilmeAtorDto> listarVinculo() {

        List<FilmeAtorModel> listaVinculoModel = filmeAtorRepository.findAll();

        List<FilmeAtorDto> listaFilmeAtorDto = new ArrayList<>();

        for (FilmeAtorModel filmeAtorModel : listaVinculoModel) {

            FilmeAtorDto filmeAtorDto = new FilmeAtorDto();

            filmeAtorDto.setFilmeAtorId(filmeAtorModel.getId());
            filmeAtorDto.setFilmeNome(filmeAtorModel.getFilmeModel().getNome());
            filmeAtorDto.setAtorNome(filmeAtorModel.getAtorModel().getNome());
            listaFilmeAtorDto.add(filmeAtorDto);
        }
        return listaFilmeAtorDto;

    }

    public boolean criarVinculo(FilmeAtorDto filmeAtorDto) {

        Optional<FilmeModel> existeFilme = filmeRepository.findByNome(filmeAtorDto.getFilmeNome());

        Optional<AtorModel> existeAtor = atorRepository.findByNome(filmeAtorDto.getAtorNome());

        if (!existeFilme.isPresent() && !existeAtor.isPresent()) {
            return false;
        }

        FilmeAtorModel newFilmeAtor = new FilmeAtorModel();

        newFilmeAtor.setFilmeModel(existeFilme.get());
        newFilmeAtor.setAtorModel(existeAtor.get());
        filmeAtorRepository.save(newFilmeAtor);
        return true;

    }

    public FilmeAtorDto obterFilmeAtorId(Long id, FilmeAtorDto filmeAtorDto) {

        Optional<FilmeAtorModel> existeFilmeAtor = filmeAtorRepository.findById(id);

        if (!existeFilmeAtor.isPresent()) {
            return null;
        }

        FilmeAtorModel newFilmeAtorModel = existeFilmeAtor.get();
        
        filmeAtorDto.setFilmeAtorId(newFilmeAtorModel.getId());
        filmeAtorDto.setFilmeNome(newFilmeAtorModel.getFilmeModel().getNome());
        filmeAtorDto.setAtorNome(newFilmeAtorModel.getAtorModel().getNome());

        return filmeAtorDto;

    }

    @Transactional
    public boolean atualizaFilmeAtor(FilmeAtorDto filmeAtorDto) {
        Optional<FilmeAtorModel> existeFilmeAtor = filmeAtorRepository.findById(filmeAtorDto.getFilmeAtorId());

        Optional<FilmeModel> existeFilme = filmeRepository.findByNome(filmeAtorDto.getFilmeNome());

        Optional<AtorModel> existeAtor = atorRepository.findByNome(filmeAtorDto.getAtorNome());

        if (!existeFilme.isPresent() && !existeAtor.isPresent()) {
            return false;
        }

        FilmeAtorModel newFilmeAtor = existeFilmeAtor.get();

        newFilmeAtor.setFilmeModel(existeFilme.get());
        newFilmeAtor.setAtorModel(existeAtor.get());

        filmeAtorRepository.save(newFilmeAtor);
        return true;
    }
    @Transactional
    public boolean excluirFilmeAtor(Long id) {

        filmeAtorRepository.deleteById(id);

        return true;

    }

}
