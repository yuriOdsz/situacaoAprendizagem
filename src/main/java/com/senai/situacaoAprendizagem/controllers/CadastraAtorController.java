package com.senai.situacaoAprendizagem.controllers;

import com.senai.situacaoAprendizagem.dtos.AtorDto;
import com.senai.situacaoAprendizagem.services.AtorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/cadastroator")
public class CadastraAtorController {

    @Autowired
    private AtorService atorService;

    @GetMapping()
    public String exibirCadastro(Model model) {

        AtorDto atorDto = new AtorDto();

        model.addAttribute("AtorDto", atorDto);

        return "cadastroator";

    }

    @PostMapping()
    public String criarAtor(@ModelAttribute("AtorDto") AtorDto atorDto) {

        boolean retorno = atorService.criarAtor(atorDto);

        if (retorno) {
            return "redirect:/listaatores";
        } else {
            return "redirect:/cadastroator?erro";
        }

    }

}
