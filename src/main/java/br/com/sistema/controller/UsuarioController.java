package br.com.sistema.controller;

import br.com.sistema.model.DTO.UsuarioDTO;
import br.com.sistema.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService service;


    @GetMapping("/listar")
    public List<UsuarioDTO> listar() {

        return service.listar();
    }

    @GetMapping("/pesquisar/{codigo}")
    public UsuarioDTO pesquisar(@PathVariable("codigo") Integer id) {

        return service.pesquisar(id);
    }
    @GetMapping("/pesquisarlogin/{login}")
    public UsuarioDTO pesquisar(@PathVariable("login") String login) {

        return service.pesquisarLogin(login);
    }

    @DeleteMapping("/excluir/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable("codigo") Integer id) {
        service.excluir(id);
    }


    @PostMapping("/incluir")
    public UsuarioDTO incluir(@RequestBody UsuarioDTO dados) {

        return service.incluir(dados);

    }
//    @PostMapping("/incluirlogin")
//    public UsuarioLogadoDTO incluirlogin(@RequestBody UsuarioLogadoDTO dados) {
//
//        return service.incluirLogin(dados);
//
//    }
//    @PostMapping("/incluir")
//    public UsuarioDTO incluir(@RequestBody UsuarioDTO dados) {
//
//        return service.incluir(dados);
//
//    }

    @PutMapping("/alterar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void alterar(@RequestBody @Valid UsuarioDTO dto) {

        service.alterar(dto);
    }


}
