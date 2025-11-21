package br.com.sistema.service;

import br.com.sistema.exceptions.CampoInvalidoException;
import br.com.sistema.exceptions.InformacaoJaCadastradaException;
import br.com.sistema.exceptions.RegistroNaoEncontradoException;
import br.com.sistema.model.DTO.GrupoDto;
import br.com.sistema.model.entity.GrupoEntity;
import br.com.sistema.repository.GrupoRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GrupoService {

    @Autowired
    private GrupoRepository repository;

    public ResponseEntity<List<GrupoDto>> listar(){

        List<GrupoEntity> listaGrupo = repository.findAll();
        List<GrupoDto> retorno = listaGrupo.stream().map(grupo-> new ModelMapper().map(grupo,GrupoDto.class)).collect(Collectors.toList());;
        return new ResponseEntity<>(retorno, HttpStatus.OK);
    }

    public ResponseEntity<GrupoDto> pesquisar (Integer id){
        GrupoEntity retorno = repository.findById(id).orElse(null);

        if(retorno == null){
            throw  new RegistroNaoEncontradoException("Registro não encontrado, ID ...:"+id);
        }
        return new ResponseEntity<>(new ModelMapper().map(retorno,GrupoDto.class),HttpStatus.FOUND) ;

    }

    public ResponseEntity<GrupoDto> incluir (GrupoDto dadosDto){
        boolean temNome = repository.existsByNome(dadosDto.getNome());

        if(temNome){
            throw  new InformacaoJaCadastradaException("Grupo já cadastrado ...:"+dadosDto.getNome());
        }

        if (dadosDto.getNome().trim().length() == 0){
            throw new CampoInvalidoException("Campo NOME obrigatório");
        }

        if (dadosDto.getSituacao().trim().length() == 0){
            throw new CampoInvalidoException("Campo SITUAÇÃO obrigatório");
        }
        GrupoEntity gravar = new ModelMapper().map(dadosDto,GrupoEntity.class);
        GrupoEntity gravado = repository.save(gravar);
       return new ResponseEntity<>(new ModelMapper().map(gravado,GrupoDto.class),HttpStatus.CREATED);
    }

    public ResponseEntity<?> excluir (Integer id){
        GrupoEntity retorno = repository.findById(id).orElse(null);

        if(retorno == null){
            throw  new RegistroNaoEncontradoException("Registro não encontrado, ID não encontrado ...:"+id);
        }
        repository.delete(retorno);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    public void alterar (GrupoDto dadosAlterado){
        GrupoEntity retorno = repository.findById(dadosAlterado.getId()).orElse(null);

        if(retorno == null){
            throw  new RegistroNaoEncontradoException("Registro não encontrado ...:"+dadosAlterado.getId());
        }
        if (dadosAlterado.getNome().trim().length() == 0){
            throw new CampoInvalidoException("Campo NOME obrigatório");
        }

        if (dadosAlterado.getSituacao().trim().length() == 0){
            throw new CampoInvalidoException("Campo SITUAÇÃO obrigatório");
        }

        retorno.setSituacao(dadosAlterado.getSituacao());
        repository.save(retorno);

    }

}