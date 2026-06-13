package com.senai.situacaoAprendizagem.services;

import com.senai.situacaoAprendizagem.dtos.AtorDto;
import com.senai.situacaoAprendizagem.models.AtorModel;
import com.senai.situacaoAprendizagem.repositories.AtorRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AtorService {

    @Autowired
    private AtorRepository atorRepository;

    public Optional<AtorModel> findByNome(String nome) {
        return atorRepository.findByNome(nome);
    }

    public boolean criarAtor(AtorDto atorDto) {
        Optional<AtorModel> existeAtor = findByNome(atorDto.getNome());

        if (existeAtor.isPresent()) {
            return false;
        }

        AtorModel newAtor = new AtorModel();

        newAtor.setNome(atorDto.getNome());

        atorRepository.save(newAtor);

        return true;
    }

    public List<AtorDto> listarAtores() {

        List<AtorModel> listaAtorModel = atorRepository.findAll();

        List<AtorDto> listaAtorDto = new ArrayList<>();

        for (AtorModel atorModel : listaAtorModel) {

            AtorDto atorResponse = new AtorDto();

            atorResponse.setAtorId(atorModel.getId());
            atorResponse.setNome(atorModel.getNome());
            listaAtorDto.add(atorResponse);

        }

        return listaAtorDto;

    }

    public AtorDto obterAtorId(Long id, AtorDto uatorDto) {

        Optional<AtorModel> existeAtor = atorRepository.findById(id);

        if (!existeAtor.isPresent()) {
            return null;
        }

        AtorModel newAtorModel = existeAtor.get();

        AtorDto newAtorDto = new AtorDto();

        newAtorDto.setAtorId(newAtorModel.getId());
        newAtorDto.setNome(newAtorModel.getNome());

        return newAtorDto;

    }

    @Transactional
    public boolean atualizaAtor(AtorDto atorDto) {

        Optional<AtorModel> existeAtor = atorRepository.findById(atorDto.getAtorId());

        AtorModel newAtor = existeAtor.get();

        newAtor.setNome(atorDto.getNome());

        atorRepository.save(newAtor);

        return true;
    }
    @Transactional
    public boolean excluirAtor(Long atorId){
        
        atorRepository.deleteById(atorId);
        
        return true;
        
    }
}
