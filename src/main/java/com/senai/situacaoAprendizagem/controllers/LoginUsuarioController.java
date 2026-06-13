package com.senai.situacaoAprendizagem.controllers;

import com.senai.situacaoAprendizagem.dtos.UsuarioDto;
import com.senai.situacaoAprendizagem.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/login")
public class LoginUsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping()
    public String exibirLogin(Model model) {

        UsuarioDto usuarioDto = new UsuarioDto();

        model.addAttribute("UsuarioDto", usuarioDto);

        return "login";
    }

    @PostMapping()
    public String realizaLogin(@ModelAttribute("UsuarioDto") UsuarioDto usuarioDto) {

        boolean retorno = usuarioService.realizaLogin(usuarioDto);

        if (retorno) {
            return "redirect:/home";
        } else {
            return "redirect:/login?erro";
        }

    }

}
