package com.senai.situacaoAprendizagem.controllers;

import com.senai.situacaoAprendizagem.dtos.UsuarioDto;
import com.senai.situacaoAprendizagem.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/atualizausuario")
public class AtualizaUsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/{usuarioId}")
    public String exibirUsuario(Model model, @PathVariable Long usuarioId, UsuarioDto usuarioDto) {

        var retornoUsuario = usuarioService.obterUsuario(usuarioId, usuarioDto);
        
        System.out.println("usuarioID:" + retornoUsuario.getUsuarioId());
        System.out.println("nome:" + retornoUsuario.getNome());

        model.addAttribute("RetornoUsuario", retornoUsuario);

        return "atualizausuario";

    }
    
    @PostMapping
    public String atualizaUsuario(@ModelAttribute("UsuarioDto") UsuarioDto usuarioDto) {
        System.out.println("ID: " + usuarioDto.getUsuarioId());
        System.out.println("Nome: " + usuarioDto.getNome());

        boolean retorno = usuarioService.atualizaUsuario(usuarioDto);

        if (retorno == true) {
            return "redirect:/listausuarios";
        } else {
            return "redirect:/atualizausuario?erro";
        }

    }

}
