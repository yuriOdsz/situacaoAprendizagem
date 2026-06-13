package com.senai.situacaoAprendizagem.controllers;

import com.senai.situacaoAprendizagem.services.UsuarioService;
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
@RequestMapping("/listausuarios")
public class ListaUsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping()
    public String obterUsuarios(Model model) {

        var listaUsuarios = usuarioService.listarUsuarios();

        model.addAttribute("listaUsuarios", listaUsuarios);
        return "listausuario";

    }
    
    @DeleteMapping("/{usuarioId}")
    @ResponseBody
    public ResponseEntity<String> excluirUsuario(@PathVariable Long usuarioId) {
        
        boolean retorno = usuarioService.excluirUsuario(usuarioId);
        
        if (retorno) {
            return new ResponseEntity<>("Usuario excluído com sucesso.", HttpStatus.OK);            
        }
        
        return new ResponseEntity<>("Usuario ao excluir perfil.", HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
