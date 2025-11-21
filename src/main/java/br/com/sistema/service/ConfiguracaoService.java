package br.com.sistema.service;

import br.com.sistema.exceptions.CampoInvalidoException;
import br.com.sistema.exceptions.RegistroNaoEncontradoException;
import br.com.sistema.model.DTO.ConfiguracaoDTO;
import br.com.sistema.model.entity.ConfiguracaoEntity;
import br.com.sistema.repository.ConfiguracaoRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConfiguracaoService {

    @Autowired
    private ConfiguracaoRepository repository;

    public List<ConfiguracaoDTO> listar() {
        List<ConfiguracaoEntity> retorno = repository.findAll();

        return retorno.stream().map(configuracao-> new ModelMapper().map(configuracao,ConfiguracaoDTO.class))
                .collect(Collectors.toList());

    }

    public ConfiguracaoDTO pesquisar(Integer id)  {
        ConfiguracaoEntity dadosPesquisado = repository.findById(id).orElse(null);

        if (dadosPesquisado == null){
            throw  new RegistroNaoEncontradoException("Registro não encontrado, ID ...:"+id);
            //throw  new RuntimeException("erro qualquer");
        }
        ConfiguracaoDTO retorno = new ModelMapper().map(dadosPesquisado,ConfiguracaoDTO.class);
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

    public ConfiguracaoDTO incluir(ConfiguracaoDTO dadosIncluir) {

        if (dadosIncluir.getNome().trim().length() == 0){
            throw  new CampoInvalidoException("Campo NOME obrigatório");
        }

        if (dadosIncluir.getNomeSistema().trim().length() == 0){
            throw  new CampoInvalidoException("Campo NOME DO SISTEMA obrigatório");
        }

        if (dadosIncluir.getSigla().length() == 0){
            throw  new CampoInvalidoException("Campo SIGLA obrigatório");
        }


        // converte DTO para Entity
        ConfiguracaoEntity gravar = new ModelMapper().map(dadosIncluir,ConfiguracaoEntity.class);
        //gravar entity
        ConfiguracaoEntity salvo = repository.save(gravar);
        //retornando DTO
        return new ModelMapper().map(salvo,ConfiguracaoDTO.class);

    }
    public void alterar(ConfiguracaoDTO dadosAlteradoDTO) {

        if (dadosAlteradoDTO.getNome().trim().length() == 0){
            throw  new CampoInvalidoException("Campo NOME obrigatório");
        }

        if (dadosAlteradoDTO.getNomeSistema().trim().length() == 0){
            throw  new CampoInvalidoException("Campo NOME DO SISTEMA obrigatório");
        }

        if (dadosAlteradoDTO.getSigla().length() == 0){
            throw  new CampoInvalidoException("Campo SIGLA obrigatório");
        }

        ModelMapper modelMapper = new ModelMapper();
        ConfiguracaoEntity dadosEncontrado = repository.findById(dadosAlteradoDTO.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não Encontrado"));

        dadosAlteradoDTO.setId(dadosEncontrado.getId());

        ConfiguracaoEntity gravarAlterado = modelMapper.map(dadosAlteradoDTO, ConfiguracaoEntity.class);

        ConfiguracaoEntity gravado = repository.save(gravarAlterado);

    }
}
