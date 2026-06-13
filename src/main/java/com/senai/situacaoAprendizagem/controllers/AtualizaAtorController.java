/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.situacaoAprendizagem.controllers;

import com.senai.situacaoAprendizagem.dtos.AtorDto;
import com.senai.situacaoAprendizagem.services.AtorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/atualizaator")
public class AtualizaAtorController {

    @Autowired
    private AtorService atorService;

    @GetMapping("/{atorId}")
    public String exibirUsuario(Model model, @PathVariable Long atorId, AtorDto atorDto) {

        var retornoAtor = atorService.obterAtorId(atorId, atorDto);

        System.out.println("usuarioID:" + retornoAtor.getAtorId());
        System.out.println("nome:" + retornoAtor.getNome());

        model.addAttribute("RetornoAtor", retornoAtor);

        return "atualizaator";

    }

    @PostMapping()
    public String atualizaAtor(@ModelAttribute("UsuarioDto") AtorDto atorDto) {
        System.out.println("ID: " + atorDto.getAtorId());
        System.out.println("Nome: " + atorDto.getNome());

        boolean retorno = atorService.atualizaAtor(atorDto);

        if (retorno == true) {
            return "redirect:/listaatores";
        } else {
            return "redirect:/atualizaator?erro";
        }

    }

}
