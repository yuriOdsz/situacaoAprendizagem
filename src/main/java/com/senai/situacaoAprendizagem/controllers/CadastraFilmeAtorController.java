package com.senai.situacaoAprendizagem.controllers;

import com.senai.situacaoAprendizagem.dtos.FilmeAtorDto;
import com.senai.situacaoAprendizagem.services.FilmeAtorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/cadastrafilmeator")
public class CadastraFilmeAtorController {

    @Autowired
    private FilmeAtorService filmeAtorService;

    @GetMapping()
    public String exibirCadastro(Model model) {

        FilmeAtorDto filmeAtorDto = new FilmeAtorDto();

        model.addAttribute("filmeAtorDto", filmeAtorDto);

        return "cadastrafilmeator";

    }

    @PostMapping()
    public String realizaCadastro(@ModelAttribute("filmeAtorDto") FilmeAtorDto filmeAtorDto) {

        boolean retorno = filmeAtorService.criarVinculo(filmeAtorDto);

        if (retorno) {
            return "redirect:/listarfilmeator";
        } else {
            return "redirect:/cadastrafilmeator?erro";
        }
    }

}
