/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.situacaoAprendizagem.controllers;

import com.senai.situacaoAprendizagem.services.AtorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/listaatores")
public class ListaAtorController {

    @Autowired
    private AtorService atorService;

    @GetMapping()
    public String obterUsuarios(Model model) {

        var listaAtores = atorService.listarAtores();

        model.addAttribute("listaAtores", listaAtores);
        return "listaAtor";

    }

    @DeleteMapping("/{atorId}")
    @ResponseBody
    public ResponseEntity<String> excluirAtor(@PathVariable Long atorId) {

        boolean retorno = atorService.excluirAtor(atorId);

        if (retorno) {
            return new ResponseEntity<>("Perfil excluído com sucesso.", HttpStatus.OK);
        }

        return new ResponseEntity<>("Erro ao excluir perfil.", HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
