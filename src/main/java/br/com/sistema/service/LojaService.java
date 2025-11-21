package br.com.sistema.service;

import br.com.sistema.exceptions.CampoInvalidoException;
import br.com.sistema.exceptions.RegistroNaoEncontradoException;
import br.com.sistema.model.DTO.LojaDTO;
import br.com.sistema.model.entity.LojaEntity;
import br.com.sistema.repository.LojaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LojaService {

    @Autowired
    private LojaRepository repository;

    public List<LojaDTO> listar() {
        List<LojaEntity> retorno = repository.findAll();

        return retorno.stream().map(loja-> new ModelMapper().map(loja,LojaDTO.class))
                .collect(Collectors.toList());

    }

    public LojaDTO pesquisar(Integer id)  {
        LojaEntity dadosPesquisado = repository.findById(id).orElse(null);

        if (dadosPesquisado == null){
            throw  new RegistroNaoEncontradoException("Registro não encontrado, ID ...:"+id);

        }
        LojaDTO retorno = new ModelMapper().map(dadosPesquisado,LojaDTO.class);
        return retorno;

    }

    public void excluir(Integer id) {
        var retorno = repository.findById(id).orElse(null);

        if (retorno != null) {
            repository.delete(retorno);
        }else{
            throw  new RegistroNaoEncontradoException("Erro na Exclusão, ID não encontrado ...:"+id);
        }

    }

    public LojaDTO incluir(LojaDTO dadosIncluir) {

        if (dadosIncluir.getDescricao().trim().length() == 0){
            throw  new CampoInvalidoException("Campo DESCRIÇÂO obrigatório");
        }

        // converte DTO para Entity
        LojaEntity gravar = new ModelMapper().map(dadosIncluir,LojaEntity.class);
        //gravar entity
        LojaEntity salvo = repository.save(gravar);
        //retornando DTO
        return new ModelMapper().map(salvo,LojaDTO.class);

    }
    public void alterar(LojaDTO dadosAlteradoDTO) {


        if (dadosAlteradoDTO.getDescricao().trim().length() == 0){
            throw  new CampoInvalidoException("Campo DESCRIÇÃO obrigatório");
        }


        ModelMapper modelMapper = new ModelMapper();
        LojaEntity dadosEncontrado = repository.findById(dadosAlteradoDTO.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não Encontrado"));

        dadosAlteradoDTO.setId(dadosEncontrado.getId());

        LojaEntity gravarAlterado = modelMapper.map(dadosAlteradoDTO, LojaEntity.class);

        LojaEntity gravado = repository.save(gravarAlterado);

    }
}
