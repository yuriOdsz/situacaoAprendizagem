package com.senai.situacaoAprendizagem.services;

import com.senai.situacaoAprendizagem.dtos.UsuarioDto;
import com.senai.situacaoAprendizagem.models.UsuarioModel;
import com.senai.situacaoAprendizagem.repositories.UsuarioRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Optional<UsuarioModel> findByEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    public boolean criarUsuario(UsuarioDto usuarioDto) {

        Optional<UsuarioModel> existeUsuario = findByEmail(usuarioDto.getEmail());

        if (existeUsuario.isPresent()) { // Se o email informado já existir, retorna false
            return false;
        }

        UsuarioModel newUser = new UsuarioModel();

        newUser.setNome(usuarioDto.getNome());
        newUser.setEmail(usuarioDto.getEmail());
        newUser.setSenha(usuarioDto.getSenha());

        usuarioRepository.save(newUser);

        return true;
    }

    public boolean realizaLogin(UsuarioDto usuarioDto) {
        Optional<UsuarioModel> existeUsuario = findByEmail(usuarioDto.getEmail());

        if (!existeUsuario.isPresent()) { //Se o usuario não existir, retorna false
            return false;
        }

        if (!existeUsuario.get().getSenha().equals(usuarioDto.getSenha())) { //Valida se a senha é a mesma do banco
            return false;
        }
        return true;

    }

    public List<UsuarioDto> listarUsuarios() {

        List<UsuarioModel> listaUsuarioModel = usuarioRepository.findAll();

        List<UsuarioDto> listaUsuarioDto = new ArrayList<>();

        for (UsuarioModel usuarioModel : listaUsuarioModel) {

            UsuarioDto userResponse = new UsuarioDto();

            userResponse.setUsuarioId(usuarioModel.getId());
            userResponse.setNome(usuarioModel.getNome());
            userResponse.setEmail(usuarioModel.getEmail());

            listaUsuarioDto.add(userResponse);

        }

        return listaUsuarioDto;

    }

    public UsuarioDto obterUsuario(Long id, UsuarioDto usuarioDto) {

        Optional<UsuarioModel> existeUsuario = usuarioRepository.findById(id);

        if (!existeUsuario.isPresent()) {
            return null;
        }

        UsuarioModel newUserModel = existeUsuario.get();

        UsuarioDto newUserDto = new UsuarioDto();

        newUserDto.setUsuarioId(newUserModel.getId());
        newUserDto.setNome(newUserModel.getNome());
        newUserDto.setEmail(newUserModel.getEmail());

        return newUserDto;

    }

    @Transactional
    public boolean atualizaUsuario(UsuarioDto usuarioDto) {

        Optional<UsuarioModel> existeUsuario = usuarioRepository.findById(usuarioDto.getUsuarioId());

        UsuarioModel newUser = existeUsuario.get();

        if (usuarioDto.getSenha() != null && !usuarioDto.getSenha().isEmpty()) {
            newUser.setSenha(usuarioDto.getSenha());
        }

        newUser.setNome(usuarioDto.getNome());
        newUser.setEmail(usuarioDto.getEmail());

        usuarioRepository.save(newUser);

        return true;
    }

    @Transactional
    public boolean excluirUsuario(Long usuarioId) {

        usuarioRepository.deleteById(usuarioId);

        return true;

    }

}
