/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.situacaoAprendizagem.controllers;

import com.senai.situacaoAprendizagem.dtos.FilmeDto;
import com.senai.situacaoAprendizagem.services.FilmeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RequestMapping("/cadastrofilme")
public class CadastraFilme {
    
    @Autowired
    private FilmeService filmeService;
    
    @GetMapping
    public String exibirCadastro(Model model){
        FilmeDto filmeDto = new FilmeDto();
        model.addAttribute("FilmeDto", filmeDto);
        return "cadastrofilmes";
    }
    
    @PostMapping
    public String realizarCadastro(@ModelAttribute("FilmeDto") FilmeDto filmeDto) {
        boolean retorno = filmeService.criarFilme(filmeDto);
        if (retorno) {
            return "redirect:/listarfilme";
        } else {
            return "redirect:cadastrofilme?erro";
        }
    }
}

