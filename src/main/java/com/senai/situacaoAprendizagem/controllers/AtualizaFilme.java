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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/atualizafilme")
public class AtualizaFilme {
    
    @Autowired
    private FilmeService filmeService;

    @GetMapping("/{id}")
    public String exibirAlteracao(Model model, @PathVariable Long id) {
        
        FilmeDto filmeDto = filmeService.obterFilme(id);
        
        model.addAttribute("filmeDto", filmeDto);
        
        return "atualizafilmes";
    }

    @PostMapping("/{id}")
    public String realizarAlteracao(@PathVariable Long id, @ModelAttribute("filmeDto") FilmeDto filmeDto) {
        
        boolean retorno = filmeService.alterarFilme(id, filmeDto);
        
        if (retorno) {
            return "redirect:/listarfilme";
        } else {
            return "redirect:/atualizafilme?erro";
        }
    }
}

