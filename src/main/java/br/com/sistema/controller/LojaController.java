package br.com.sistema.controller;

import br.com.sistema.model.DTO.LojaDTO;
import br.com.sistema.service.LojaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loja")
public class LojaController {

    @Autowired
    private LojaService service;

    @GetMapping("/listar")
    public List<LojaDTO> listar() {

        return service.listar();
    }

    @GetMapping("/pesquisar/{codigo}")
    public LojaDTO pesquisar(@PathVariable("codigo") Integer id) {

        return service.pesquisar(id);
    }

    @DeleteMapping("/excluir/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable("codigo") Integer id) {
        service.excluir(id);
    }

    @PostMapping("/incluir")
    public LojaDTO incluir(@RequestBody @Valid LojaDTO dadosDTO) {

        return service.incluir(dadosDTO);

    }

    @PutMapping("/alterar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void alterar(@RequestBody @Valid LojaDTO dto) {

        service.alterar(dto);
    }

}
