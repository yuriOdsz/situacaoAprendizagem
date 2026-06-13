package com.senai.situacaoAprendizagem.controllers;

import com.senai.situacaoAprendizagem.services.FilmeAtorService;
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
@RequestMapping("/listarfilmeator")
public class ListaFilmeAtorController {

    @Autowired
    private FilmeAtorService filmeAtorService;

    @GetMapping()
    public String obterVinculos(Model model) {

        var listaVinculos = filmeAtorService.listarVinculo();

        model.addAttribute("listaVinculos", listaVinculos);
        return "listarfilmeator";
    }
    @DeleteMapping("/{id}")
    @ResponseBody
    public ResponseEntity<String> excluirFilmeAtor(@PathVariable Long id) {

        boolean retorno = filmeAtorService.excluirFilmeAtor(id);

        if (retorno) {
            return new ResponseEntity<>("Perfil excluído com sucesso.", HttpStatus.OK);
        }

        return new ResponseEntity<>("Erro ao excluir perfil.", HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
    
}
