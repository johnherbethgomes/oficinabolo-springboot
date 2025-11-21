package br.com.sistema.controller;

import br.com.sistema.model.DTO.GrupoPaginaConsultaDTO;
import br.com.sistema.model.DTO.GrupoPaginaConsultaReduzidaDTO;
import br.com.sistema.model.DTO.GrupoPaginaDTO;
import br.com.sistema.service.GrupoPaginaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/grupopagina")
public class GrupoPaginaController {

    @Autowired
    private GrupoPaginaService service;

    @GetMapping("/listar")
    public List<GrupoPaginaConsultaDTO> listar() {

        return service.listar();
    }

    @GetMapping("/pesquisar/{codigo}")
    public GrupoPaginaConsultaReduzidaDTO pesquisar(@PathVariable("codigo") Integer id) {

        return service.pesquisar(id);
    }

    @DeleteMapping("/excluir/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable("codigo") Integer id) {
        service.excluir(id);
    }

    @PostMapping("/incluir")
    public GrupoPaginaDTO incluir(@RequestBody @Valid GrupoPaginaDTO dadosDTO) {

        return service.incluir(dadosDTO);

    }


}
