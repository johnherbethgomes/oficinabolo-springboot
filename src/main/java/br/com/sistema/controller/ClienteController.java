package br.com.sistema.controller;

import br.com.sistema.model.DTO.ClienteDTO;
import br.com.sistema.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteService service;

    @GetMapping("/listar")
    public List<ClienteDTO> listar() {

        return service.listar();
    }

    @GetMapping("/pesquisar/{codigo}")
    public ClienteDTO pesquisar(@PathVariable("codigo") Integer id) {

        return service.pesquisar(id);
    }

    @DeleteMapping("/excluir/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable("codigo") Integer id) {
        service.excluir(id);
    }

    @PostMapping("/incluir")
    public ClienteDTO incluir(@RequestBody @Valid ClienteDTO dadosDTO) {

        return service.incluir(dadosDTO);

    }

    @PutMapping("/alterar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void alterar(@RequestBody @Valid ClienteDTO dto) {

        service.alterar(dto);
    }

}
