package br.com.sistema.controller;

import br.com.sistema.model.DTO.PaginaDTO;
import br.com.sistema.service.PaginaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagina")
public class PaginaController {

    @Autowired
    private PaginaService service;

    @GetMapping("/listar")
    public List<PaginaDTO> listar() {

        return service.listar();
    }

    @GetMapping("/pesquisar/{codigo}")
    public PaginaDTO pesquisar(@PathVariable("codigo") Integer id) {

        return service.pesquisar(id);
    }

    @DeleteMapping("/excluir/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable("codigo") Integer id) {
        service.excluir(id);
    }

    @PostMapping("/incluir")
    public PaginaDTO incluir(@RequestBody @Valid PaginaDTO dadosDTO) {

        return service.incluir(dadosDTO);

    }

    @PutMapping("/alterar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void alterar(@RequestBody @Valid PaginaDTO dto) {

        service.alterar(dto);
    }

}
