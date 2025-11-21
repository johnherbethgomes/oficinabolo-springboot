package br.com.sistema.controller;

import br.com.sistema.model.DTO.GrupoDto;
import br.com.sistema.service.GrupoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/grupo")
public class GrupoController {

    @Autowired
    private GrupoService service;

    @GetMapping("/listar")
    public ResponseEntity<List<GrupoDto>> listar(){

        return service.listar();
    }

    @GetMapping("/pesquisar/{codigo}")
    public ResponseEntity<GrupoDto> pesquisar(@PathVariable("codigo") Integer id){

        return service.pesquisar(id);
    }
    @PostMapping("/incluir")
    public ResponseEntity<GrupoDto> incluir(@RequestBody GrupoDto dadosIncluir){

        return service.incluir(dadosIncluir);
    }
    @PutMapping("/alterar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void alterar(@RequestBody GrupoDto dadosAlterar){
        service.alterar(dadosAlterar);
    }

    @DeleteMapping("/excluir/{codigo}")
    public void excluir(@PathVariable("codigo") Integer id){
        service.excluir(id);
    }
}
