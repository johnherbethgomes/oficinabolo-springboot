package br.com.sistema.controller;

import br.com.sistema.model.DTO.LoginDTO;
import br.com.sistema.service.AcessoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/acesso")
public class LogarController {
    @Autowired
    private AcessoService service;
    @PostMapping("/login")
    public LoginDTO login(@RequestBody LoginDTO logar){
        return service.logar(logar);
    }
}
