package com.senai.situacaoAprendizagem.controllers;

import com.senai.situacaoAprendizagem.dtos.FilmeAtorDto;
import com.senai.situacaoAprendizagem.services.FilmeAtorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/atualizafilmeator")
public class AtualizaFilmeAtorController {

    @Autowired
    private FilmeAtorService filmeAtorService;

    @GetMapping("/{id}")
    public String exibirRegistro(Model model, @PathVariable Long id, FilmeAtorDto filmeAtorDto) {

        var retornoFilmeAtor = filmeAtorService.obterFilmeAtorId(id, filmeAtorDto);
        
        System.out.println("Id: " + retornoFilmeAtor.getFilmeAtorId());

        model.addAttribute("RetornoFilmeAtor", retornoFilmeAtor);

        return "atualizafilmeator";
    }

    @PostMapping()
    public String atualizaFilmeAtor(@ModelAttribute("RetornoFilmeAtor") FilmeAtorDto filmeAtorDto) {

        boolean retorno = filmeAtorService.atualizaFilmeAtor(filmeAtorDto);
        
        System.out.println("Retorno:" + retorno);

        if (retorno == true) {
            return "redirect:/listarfilmeator";
        } else {
            return "redirect:/atualizafilmeator?erro";
        }

    }
}
