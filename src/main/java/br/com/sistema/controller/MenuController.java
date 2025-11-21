package br.com.sistema.controller;

import br.com.sistema.model.DTO.MenuDto;
import br.com.sistema.service.MenuService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private MenuService service;

    @GetMapping("/listar")
    public List<MenuDto> listar() {

        return service.listar();
    }

    @GetMapping("/pesquisar/{codigo}")
    public MenuDto pesquisar(@PathVariable("codigo") Integer id) {

        return service.pesquisar(id);
    }

    @DeleteMapping("/excluir/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable("codigo") Integer id) {
        service.excluir(id);
    }

    @PostMapping("/incluir")
    public MenuDto incluir(@RequestBody @Valid MenuDto dadosDTO) {

        return service.incluir(dadosDTO);

    }

    @PutMapping("/alterar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void alterar(@RequestBody @Valid MenuDto dto) {

        service.alterar(dto);
    }

}
