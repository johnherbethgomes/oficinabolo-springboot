package br.com.sistema.service;

import br.com.sistema.exceptions.RegistroNaoEncontradoException;
import br.com.sistema.model.DTO.LoginDTO;
import br.com.sistema.repository.UsuarioLogarRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class AcessoService {
    @Autowired
    private UsuarioLogarRepository repository;
    public LoginDTO logar(LoginDTO login){
        var retorno = repository.findAllById(Collections.singleton(login.getUsername().toString()));
        if (retorno == null){
            throw new RegistroNaoEncontradoException("Usuário náo encontrado");
        }
        return new ModelMapper().map(retorno,LoginDTO.class);
    }
}
