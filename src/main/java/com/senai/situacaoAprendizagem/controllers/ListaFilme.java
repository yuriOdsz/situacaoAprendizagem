
package com.senai.situacaoAprendizagem.controllers;

import com.senai.situacaoAprendizagem.dtos.FilmeDto;
import com.senai.situacaoAprendizagem.services.FilmeService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author ana_kasburg
 */
@Controller
@RequestMapping("/listarfilme")
public class ListaFilme {
    
    @Autowired
    private FilmeService filmeService;
    
    @GetMapping
    public String exibirLista(Model model){
        List<FilmeDto> retorno = filmeService.listarFilmes();
        
        model.addAttribute("filmes", retorno);
        
        return "listarfilmes";
        
    } 
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluirFilme(@PathVariable long id) {

        boolean retorno = filmeService.deletarFilme(id);

        if (retorno) {
            return new ResponseEntity<>("Filme excluído com sucesso.", HttpStatus.OK);
        }
        return new ResponseEntity<>("Erro ao excluir filme.", HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
}
