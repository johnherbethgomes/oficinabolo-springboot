package br.com.sistema.controller;

import br.com.sistema.model.DTO.ConfiguracaoDTO;
import br.com.sistema.service.ConfiguracaoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/configuracao")
public class ConfiguracaoController {

    @Autowired
    private ConfiguracaoService service;

    @GetMapping("/listar")
    public List<ConfiguracaoDTO> listar() {

        return service.listar();
    }

    @GetMapping("/pesquisar/{codigo}")
    public ConfiguracaoDTO pesquisar(@PathVariable("codigo") Integer id) {

        return service.pesquisar(id);
    }

    @DeleteMapping("/excluir/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable("codigo") Integer id) {
        service.excluir(id);
    }

    @PostMapping("/incluir")
    public ConfiguracaoDTO incluir(@RequestBody @Valid ConfiguracaoDTO dadosDTO) {

        return service.incluir(dadosDTO);

    }

    @PutMapping("/alterar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void alterar(@RequestBody @Valid ConfiguracaoDTO dto) {

        service.alterar(dto);
    }

}
