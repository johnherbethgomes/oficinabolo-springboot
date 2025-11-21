package br.com.sistema.service;

import br.com.sistema.exceptions.CampoInvalidoException;
import br.com.sistema.exceptions.RegistroNaoEncontradoException;
import br.com.sistema.model.DTO.ClienteDTO;
import br.com.sistema.model.entity.ClienteEntity;
import br.com.sistema.repository.ClienteRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    public List<ClienteDTO> listar() {

        List<ClienteEntity> retorno = repository.listaLimite(5);

        return retorno.stream().map(menu-> new ModelMapper().map(menu,ClienteDTO.class))
                .collect(Collectors.toList());

    }

    public ClienteDTO pesquisar(Integer id)  {
        ClienteEntity dadosPesquisado = repository.findById(id).orElse(null);

        if (dadosPesquisado == null){
            throw  new RegistroNaoEncontradoException("Registro não encontrado, ID ...:"+id);
            //throw  new RuntimeException("erro qualquer");
        }
        ClienteDTO retorno = new ModelMapper().map(dadosPesquisado,ClienteDTO.class);
        return retorno;

        // caso o retorno seja um objeto optional
        // Optional.of(retorno)

    }

    public void excluir(Integer id) {
        var retorno = repository.findById(id).orElse(null);

        if (retorno != null) {
            repository.delete(retorno);
        }else{
            throw  new RegistroNaoEncontradoException("Erro na Exclusão, ID não encontrado ...:"+id);
        }

    }

    public ClienteDTO incluir(ClienteDTO dadosIncluir) {

        if (dadosIncluir.getNome().trim().length() == 0){
            throw  new CampoInvalidoException("Campo NOME obrigatório");
        }


        // converte DTO para Entity
        ClienteEntity gravar = new ModelMapper().map(dadosIncluir,ClienteEntity.class);
        //gravar entity
        ClienteEntity salvo = repository.save(gravar);
        //retornando DTO
        return new ModelMapper().map(salvo,ClienteDTO.class);

    }
    public void alterar(ClienteDTO dadosAlteradoDTO) {

        if (dadosAlteradoDTO.getNome().trim().length() == 0){
            throw  new CampoInvalidoException("Campo NOME obrigatório");
        }


        ModelMapper modelMapper = new ModelMapper();
        ClienteEntity dadosEncontrado = repository.findById(dadosAlteradoDTO.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não Encontrado"));

        dadosAlteradoDTO.setId(dadosEncontrado.getId());

        ClienteEntity gravarAlterado = modelMapper.map(dadosAlteradoDTO, ClienteEntity.class);

        ClienteEntity gravado = repository.save(gravarAlterado);

    }
}
